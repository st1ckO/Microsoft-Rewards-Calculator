package com.github.st1cko.repository;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.st1cko.model.History;
import com.github.st1cko.model.TreeNode;
import com.github.st1cko.model.User;

public class HistoryRepository {
    private final User user;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public HistoryRepository(User user) throws SQLException, IOException {
        this.user = user;
        
        loadAllHistory();
    }

    private record HistoryJson (
        int version,
        Node root
    ) {
        public record Node(
            String displayText,
            int points,
            List<Node> children
        ) {}
    }

    private record HistoryMetadata(
        int id,
        LocalDateTime createdAt,
        int startingPoints,
        int targetPoints,
        int totalPointsGained,
        LocalDate targetReachedDate,
        String fileName
    ) {}

    private HistoryJson.Node toJsonNode(TreeNode node) {
        List<HistoryJson.Node> children = new ArrayList<>();

        for (TreeNode child : node.getChildren()) {
            children.add(toJsonNode(child));
        }

        return new HistoryJson.Node(
                node.getDisplayText(),
                node.getPoints(),
                children
        );
    }

    
    private TreeNode fromJsonNode(HistoryJson.Node node) {

        List<TreeNode> children = new ArrayList<>();

        for (HistoryJson.Node child : node.children()) {
            children.add(fromJsonNode(child));
        }

        return new TreeNode(
                node.displayText(),
                node.points(),
                children
        );
    }

    public int save(History history) throws SQLException, IOException {
        String fileName = "history_" + UUID.randomUUID() + ".json";
        Path directory = Database.getHistoryDirectory();
        Path file = directory.resolve(fileName);

        // Create the json file
        HistoryJson json = new HistoryJson(1, toJsonNode(history.getRoot()));
        Path tempFile = Files.createTempFile(directory, "history_", ".tmp");
        
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(tempFile.toFile(), json);
            
            try {
                Files.move(tempFile, file, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(tempFile, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(tempFile);
        }

        // Save to database
        try (Connection connection = Database.getConnection()) {
            connection.setAutoCommit(false);

            try {
                // Shift existing histories down
                try (PreparedStatement statement = 
                            connection.prepareStatement(
                                    """
                                    UPDATE histories
                                    SET display_order = display_order + 1
                                    """
                            )) {
                                statement.executeUpdate();
                }

                String query = """
                    INSERT INTO histories (
                        created_at, starting_points, target_points, 
                        total_points_gained, target_reached_date, 
                        file_name, display_order
                    )
                    VALUES (?, ?, ?, ?, ?, ?, 0)
                    """;
                
                int historyId;

                try (PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
                    statement.setString(1, history.getCreatedAt().toString());
                    statement.setInt(2, history.getStartingPoints());
                    statement.setInt(3, history.getTargetPoints());
                    statement.setInt(4, history.getTotalPointsGained());
                    statement.setString(5, history.getTargetReachedDate().toString());
                    statement.setString(6, fileName);

                    statement.executeUpdate();

                    try (ResultSet keys = statement.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("Failed to generate history ID.");
                        }

                        historyId = keys.getInt(1);
                    }
                }

                connection.commit();
                return historyId;
            } catch (SQLException e) {
                connection.rollback();
                Files.deleteIfExists(file);
                throw e;
            }
        }
    }


    public void loadAllHistory() throws SQLException, IOException {
        List<HistoryMetadata> metadataList = new ArrayList<>();

        // Retrieve history metadata
        String sql = """
            SELECT *
            FROM histories
            ORDER BY display_order DESC
            """;

        try (Connection connection = Database.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                metadataList.add(new HistoryMetadata(
                        result.getInt("id"),
                        LocalDateTime.parse(result.getString("created_at")),
                        result.getInt("starting_points"),
                        result.getInt("target_points"),
                        result.getInt("total_points_gained"),
                        LocalDate.parse(result.getString("target_reached_date")),
                        result.getString("file_name")
                ));
            }
        }

        // Reconstruct each History
        Path directory = Database.getHistoryDirectory();

        for (HistoryMetadata metadata : metadataList) {
            Path file = directory.resolve(metadata.fileName());

            if (!Files.isRegularFile(file)) {
                continue;
                // throw new IOException("History file is missing: " + metadata.fileName());
            }

            // Read JSON
            HistoryJson json = objectMapper.readValue(
                file.toFile(),
                HistoryJson.class
            );

            if (json.version() != 1) {
                continue;
                // throw new IOException("Unsupported history JSON version: " + json.version());
            }

            // Reconstruct TreeNode
            TreeNode root = fromJsonNode(json.root());

            // Reconstruct History
            History history = new History(
                root,
                metadata.createdAt(),
                metadata.startingPoints(),
                metadata.targetPoints(),
                metadata.totalPointsGained(),
                metadata.targetReachedDate()
            );

            history.setId(metadata.id());
            user.addHistory(history);
        }
    }

    public boolean delete(int id) throws SQLException, IOException {
        String fileName;

        // Find the JSON filename
        String query = """
            SELECT file_name
            FROM histories
            WHERE id = ?
            """;

        try (Connection connection = Database.getConnection();
            PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {

                if (!result.next()) {
                    return false;
                }

                fileName = result.getString("file_name");
            }
        }

        // Delete metadata and adjust ordering
        try (Connection connection = Database.getConnection()) {
            connection.setAutoCommit(false);

            try {
                int deletedOrder;

                // Get the history's current display order
                try (PreparedStatement statement =
                            connection.prepareStatement(
                                    "SELECT display_order FROM histories WHERE id = ?")) {

                    statement.setInt(1, id);

                    try (ResultSet result = statement.executeQuery()) {
                        if (!result.next()) {
                            connection.rollback();
                            return false;
                        }

                        deletedOrder = result.getInt("display_order");
                    }
                }

                // Delete metadata
                try (PreparedStatement statement =
                            connection.prepareStatement(
                                    "DELETE FROM histories WHERE id = ?")) {

                    statement.setInt(1, id);
                    statement.executeUpdate();
                }

                // Shift remaining histories upward
                try (PreparedStatement statement =
                            connection.prepareStatement("""
                                UPDATE histories
                                SET display_order = display_order - 1
                                WHERE display_order > ?
                                """)) {

                    statement.setInt(1, deletedOrder);
                    statement.executeUpdate();
                }

                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }

        // Delete the associated JSON file
        Path file = Database.getHistoryDirectory().resolve(fileName);
        Files.deleteIfExists(file);

        return true;
    }

}
