package com.github.st1cko.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.model.Quest;
import com.github.st1cko.model.QuestFrequency;
import com.github.st1cko.model.Streak;
import com.github.st1cko.model.User;

public class UserRepository {
    private final User user;

    public UserRepository(User user) throws SQLException {
        this.user = user;
        load();
        
        if (user.isEmpty()) {
            seed();
            save();
        }
    }

    public User getUser() {
        return user;
    }

    public void load() throws SQLException {
        try (Connection connection = Database.getConnection()) {
            loadUser(connection);
            loadStreaks(connection);
            loadQuests(connection);
            loadMonthlyBonuses(connection);
        }
    }

    private void loadUser(Connection connection) throws SQLException {
        String query = """
        SELECT stamp_count, current_points, target_points
        FROM user
        WHERE id = 1
        """;

        try (PreparedStatement statement = connection.prepareStatement(query); var result = statement.executeQuery()) {
            if (result.next()) {
                user.setStampCount(result.getInt("stamp_count"));
                user.setCurrentPoints(result.getInt("current_points"));
                user.setTargetPoints(result.getInt("target_points"));
            }
        }
    }

    private void loadStreaks(Connection connection) throws SQLException {
        String query = "SELECT * FROM streaks ORDER BY id";

        try (PreparedStatement statement = connection.prepareStatement(query); var result = statement.executeQuery()) {
            while (result.next()) {
                Streak streak = new Streak(
                    result.getString("title"),
                    Arrays.asList(result.getString("points").strip().split(","))
                        .stream()
                        .map(Integer::parseInt)
                        .toList(),
                    result.getInt("days_claimed")
                );

                user.addStreak(streak);
            }
        }
    }

    private void loadQuests(Connection connection) throws SQLException {
        String query = "SELECT * FROM quests ORDER BY id";

        try (PreparedStatement statement = connection.prepareStatement(query); var result = statement.executeQuery()) {
            while (result.next()) {
                Quest quest = new Quest(
                    result.getString("title"),
                    QuestFrequency.valueOf(result.getString("frequency")),
                    result.getInt("points"),
                    result.getInt("is_claimed_daily") == 0 ? false : true,
                    result.getInt("days_needed_to_complete"),
                    result.getInt("days_claimed")
                );

                user.addQuest(quest);
            }
        }
    }

    private void loadMonthlyBonuses(Connection connection) throws SQLException {
        String query = "SELECT * FROM monthly_bonuses ORDER BY id";

        try (PreparedStatement statement = connection.prepareStatement(query); var result = statement.executeQuery()) {
            while (result.next()) {
                MonthlyBonus bonus = new MonthlyBonus(
                    result.getString("title"),
                    result.getInt("points")
                );

                user.addMonthlyBonus(bonus);
            }
        }
    }

    private void seed() {
        final int ONE = 1;
        // Streaks
        Streak streak1 = new Streak("Bing Search Streak", List.of(60, 60, 60, 60, 60, 60, 157), ONE);
        Streak streak2 = new Streak("Daily Set Streak", List.of(30, 30, 30, 30, 30, 30, 100), ONE);
        Streak streak3 = new Streak("Edge Browsing Streak", List.of(5, 10, 20, 30, 40, 80, 120), ONE);
        Streak streak4 = new Streak("Bing App Streak", List.of(5, 5, 10, 10, 15, 15, 50), ONE);
        Streak streak5 = new Streak("Visual Search Streak", List.of(5, 5, 5, 5, 5, 5, 100), ONE);

        user.addStreak(streak1);
        user.addStreak(streak2);
        user.addStreak(streak3);
        user.addStreak(streak4);
        user.addStreak(streak5);

        // Quests
        Quest quest1 = Quest.weeklyQuestClaimedDaily("Rewards App Exclusive", 10, ONE);
        Quest quest2 = Quest.monthlyQuest("Monthly 50", 50, 5, ONE);
        Quest quest3 = Quest.oneTimeQuest("One-Time 100", 100, 4, ONE);
        Quest quest4 = Quest.weeklyQuestClaimedDaily("Daily 5", 5, ONE);
        Quest quest5 = Quest.weeklyQuestClaimedOnce("Weekly 30", 30, ONE, ONE);
        Quest quest6 = Quest.weeklyQuestClaimedDaily("Bing App News", 30, ONE);

        user.addQuest(quest1);
        user.addQuest(quest2);
        user.addQuest(quest3);
        user.addQuest(quest4);
        user.addQuest(quest5);
        user.addQuest(quest6);

        // Monthly Bonus
        MonthlyBonus bonus1 = new MonthlyBonus("Bing Star Bonus", 30);
        MonthlyBonus bonus2 = new MonthlyBonus("Level Up Bonus", 420);
        MonthlyBonus bonus3 = new MonthlyBonus("Default Search bonus", 210);

        user.addMonthlyBonus(bonus1);
        user.addMonthlyBonus(bonus2);
        user.addMonthlyBonus(bonus3);
    }

    public void save() throws SQLException {
        try (Connection connection = Database.getConnection()) {
            connection.setAutoCommit(false);

            try {
                saveUser(connection);
                saveStreaks(connection);
                saveQuests(connection);
                saveMonthlyBonuses(connection);

                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        } 
    }

    private void saveUser(Connection connection) throws SQLException {
        String query = """
            INSERT OR REPLACE INTO user
            (id, stamp_count, current_points, target_points)
            VALUES (1, ?, ?, ?)
            """;

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, user.getStampCount());
            statement.setInt(2, user.getCurrentPoints());
            statement.setInt(3, user.getTargetPoints());

            statement.executeUpdate();
        }
    }

    private void saveStreaks(Connection connection) throws SQLException {
        try (PreparedStatement delete = connection.prepareStatement("DELETE FROM streaks")) {
            delete.executeUpdate();
        }

        String query = """
            INSERT INTO streaks (title, points, days_claimed)
            VALUES (?, ?, ?)
            """;

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            for (Streak streak : user.getStreaks()) {
                String points = streak.getPointsList()
                                    .stream()
                                    .map(String::valueOf)
                                    .collect(Collectors.joining(","));

                statement.setString(1, streak.getTitle());
                statement.setString(2, points);
                statement.setInt(3, streak.getDaysClaimed());
                statement.addBatch();
            }

            statement.executeBatch();
        }
    }

    private void saveQuests(Connection connection) throws SQLException {
        try (PreparedStatement delete = connection.prepareStatement("DELETE FROM quests")) {
            delete.executeUpdate();
        }

        String query = """
            INSERT INTO quests (
                title, frequency, points, is_claimed_daily,
                days_needed_to_complete, days_claimed
            )
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            for (Quest quest : user.getQuests()) {
                statement.setString(1, quest.getTitle());
                statement.setString(2, quest.getFrequency().name());
                statement.setInt(3, quest.getPoints());
                statement.setInt(4, quest.isClaimedDaily() ? 1 : 0);
                statement.setInt(5, quest.getDaysNeededToComplete());
                statement.setInt(6, quest.getDaysClaimed());
                statement.addBatch();
            }

            statement.executeBatch();
        }
    }

    private void saveMonthlyBonuses(Connection connection) throws SQLException {
        try (PreparedStatement delete = connection.prepareStatement("DELETE FROM monthly_bonuses")) {
            delete.executeUpdate();
        }

        String query = """
            INSERT INTO monthly_bonuses (title, points)
            VALUES (?, ?)
        """;

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            for (MonthlyBonus bonus : user.getMonthlyBonuses()) {
                statement.setString(1, bonus.getTitle());
                statement.setInt(2, bonus.getPoints());
                statement.addBatch();
            }

            statement.executeBatch();
        }
    }
}
