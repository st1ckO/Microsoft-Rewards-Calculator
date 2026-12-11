package com.github.st1cko.repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private static final Path DB_DIRECTORY = getDatabaseDirectory();

    private static final String DB_URL = "jdbc:sqlite:" + DB_DIRECTORY.resolve("calculator.db");

    private Database() {}

    private static Path getDatabaseDirectory() {
        String appData = System.getenv("APPDATA");

        if (appData != null && !appData.isBlank()) {
            return Paths.get(appData, "MicrosoftRewardsCalculator");
        }

        return Paths.get(
            System.getProperty("user.home"),
            ".microsoft-rewards-calculator"
        );
    }

    public static Path getDatabaseDirectoryPath() {
        return DB_DIRECTORY;
    }

    public static Path getHistoryDirectory() throws IOException {
        Path directory = DB_DIRECTORY.resolve("histories");
        Files.createDirectories(directory);

        return directory;
    }

    public static Connection getConnection() throws SQLException {
        try {
            Files.createDirectories(DB_DIRECTORY);
        } catch (IOException e) {
            throw new SQLException("Unable to create database directory.", e);
        }

        Connection connection = DriverManager.getConnection(DB_URL);

        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        }

        return connection;
    }

    public static void initialize() throws SQLException {
        String[] queries = {
            """
            CREATE TABLE IF NOT EXISTS user (
                id INTEGER PRIMARY KEY CHECK (id = 1),
                stamp_count INTEGER NOT NULL DEFAULT 0,
                current_points INTEGER NOT NULL DEFAULT 0,
                target_points INTEGER NOT NULL DEFAULT 1
            )
            """,

            """
            INSERT OR IGNORE INTO USER (id) VALUES (1)
            """,
            
            """
            CREATE TABLE IF NOT EXISTS streaks (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                points TEXT NOT NULL,
                days_claimed INTEGER NOT NULL
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS quests (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                frequency TEXT NOT NULL,
                points INTEGER NOT NULL,
                is_claimed_daily INTEGER NOT NULL ,
                days_needed_to_complete INTEGER NOT NULL,
                days_claimed INTEGER NOT NULL
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS monthly_bonuses (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                points INTEGER NOT NULL
            )
            """,

            """
            CREATE TABLE IF NOT EXISTS histories (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                created_at TEXT NOT NULL,
                starting_points INTEGER NOT NULL,
                target_points INTEGER NOT NULL,
                total_points_gained INTEGER NOT NULL,
                target_reached_date TEXT NOT NULL,
                file_name TEXT NOT NULL UNIQUE,
                display_order INTEGER NOT NULL
            )
            """
        };

        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            for (String query : queries) {
                statement.execute(query);
            }
        }
    }
}
