package com.github.st1cko.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.github.st1cko.model.History;
import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.model.Quest;
import com.github.st1cko.model.QuestFrequency;
import com.github.st1cko.model.PointSource;
import com.github.st1cko.model.Streak;
import com.github.st1cko.model.TreeNode;
import com.github.st1cko.model.User;
import com.github.st1cko.repository.HistoryRepository;

//! Assumes that all points and progress are done for the day so the calculation starts the next day
public class SimulationService {
    private final User user;

    public SimulationService(User user) {
        this.user = user;
    }

    public History simulateToReachTarget() {
        TreeNode root = new TreeNode("root", 0, new ArrayList<>());
        int accumulatedPoints = user.getCurrentPoints();
        int targetPoints = user.getTargetPoints();
        LocalDate currentDate = LocalDate.now().plusDays(1);
        int stampCount = user.getStampCount();

        // Progress tracker for each trackable point source
        Map<PointSource, Integer> progress = new HashMap<>();
        for (PointSource source : user.getTrackables()) {
            if (source.getClass() == Streak.class) {
                progress.put(source, source.getDaysClaimed() % 7);
            }

            // Don't add a daily claimed quest
            if (source instanceof Quest quest) {
                if (!quest.isClaimedDaily()) {
                    progress.put(source, source.getDaysClaimed());
                }
            }
        }

        DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("MMMM yyyy");
        DateTimeFormatter dayFormatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy");
        boolean isOneTimeQuestDone = false;
        boolean isNewMonth = false;
        boolean isNewWeek = false;

        while (accumulatedPoints < targetPoints) {
            TreeNode month = new TreeNode(currentDate.format(monthFormatter), 0, new ArrayList<>());
            boolean isMonthlyQuestDone = false;
            LocalDate nextMonth = QuestFrequency.MONTHLY.getNextReset(currentDate);

            // Simulate each month
            while (accumulatedPoints < targetPoints && currentDate.isBefore(nextMonth)) {
                LocalDate nextWeek = QuestFrequency.WEEKLY.getNextReset(currentDate);
                boolean isWeeklyQuestDone = false;

                // Simulate each week
                while (accumulatedPoints < targetPoints && currentDate.isBefore(nextWeek) && currentDate.isBefore(nextMonth)) {
                    TreeNode day = new TreeNode(currentDate.format(dayFormatter), 0, new ArrayList<>());

                    // Monthly Bonus
                    if (currentDate.getDayOfMonth() == 1) {
                        TreeNode monthlyBonus = new TreeNode("Monthly Bonus", 0, new ArrayList<>());

                        for (MonthlyBonus source : user.getMonthlyBonuses()) {
                            monthlyBonus.add(new TreeNode(source.getTitle(), source.getPoints()));
                        }

                        if (!monthlyBonus.isEmpty()) {
                            day.add(monthlyBonus);
                        }
                    }

                    // Streak
                    TreeNode streak = new TreeNode("Streak", 0, new ArrayList<>());
                    
                    for (Streak source : user.getStreaks()) {
                        int index = progress.get(source);
                        streak.add(new TreeNode(source.getTitle(), source.getPoints(index)));
                        progress.put(source, (index + 1) % 7);

                        // Every 7th day claim
                        if (index == 6) {
                            stampCount++;
                        }
                    }

                    if (!streak.isEmpty()) {
                        day.add(streak);
                    }

                    // 12 Stamp Bonus
                    if (stampCount >= 12) {
                        day.add(new TreeNode("Stamp Bonus", 1000));
                        stampCount %= 12;
                    }
                    
                    TreeNode quest = new TreeNode("Quest", 0, new ArrayList<>());

                    // One-Time Quest
                    if (!isOneTimeQuestDone) {
                        isOneTimeQuestDone = simulateQuest(progress, quest, QuestFrequency.ONE_TIME, isNewWeek, isNewMonth);
                    }

                    // Once Weekly Quest
                    if (!isWeeklyQuestDone) {
                        isWeeklyQuestDone = simulateQuest(progress, quest, QuestFrequency.WEEKLY, isNewWeek, isNewMonth);
                    }

                    // Daily Weekly Quest
                    for (Quest source : user.getQuests()) {
                        if (source.getFrequency() == QuestFrequency.WEEKLY && source.isClaimedDaily()) {
                            quest.add(new TreeNode(source.getTitle(), source.getPoints()));
                        }
                    }
                    
                    // Monthly Quest
                    if (!isMonthlyQuestDone) {
                        isMonthlyQuestDone = simulateQuest(progress, quest, QuestFrequency.MONTHLY, isNewWeek, isNewMonth);
                    }

                    if (!quest.isEmpty()) {
                        day.add(quest);
                    }

                    month.add(day);
                    accumulatedPoints += day.getPoints();
                    currentDate = currentDate.plusDays(1);
                }
                // Reset weeklies progress
                if (!currentDate.isBefore(nextWeek)) {
                    isNewWeek = true;
                    resetProgress(progress, QuestFrequency.WEEKLY);
                }
            }

            root.add(month);
            isNewMonth = true;
            resetProgress(progress, QuestFrequency.MONTHLY);
        }

        History history = new History(root, LocalDateTime.now(), user.getCurrentPoints(), targetPoints, root.getPoints(), currentDate.minusDays(1));
        return history;
    }

    private boolean simulateQuest(Map<PointSource, Integer> progress, TreeNode quest, QuestFrequency frequency, boolean isNewWeek, boolean isNewMonth) {
        boolean isQuestDone = true;

        for (Quest source : user.getQuests()) {
            if (source.getFrequency() == frequency && !source.isClaimedDaily()) {
                // If quest is claimed on the first week/month then skip progressing it until new week/month
                if ((frequency == QuestFrequency.WEEKLY && !isNewWeek ||
                    frequency == QuestFrequency.MONTHLY && !isNewMonth) &&
                    (source.getDaysClaimed() == source.getDaysNeededToComplete())) {
                    continue;
                }

                int questProgress = progress.get(source) + 1;
                progress.put(source, questProgress);

                if (questProgress == source.getDaysNeededToComplete()) {
                    quest.add(new TreeNode(source.getTitle(), source.getPoints()));
                } else {
                    isQuestDone = false;
                }
            }
        }

        return isQuestDone;
    }

    private void resetProgress(Map<PointSource, Integer> progress, QuestFrequency frequency) {
        for (PointSource source : progress.keySet()) {
            if (source instanceof Quest quest && quest.getFrequency() == frequency) {
                progress.put(source, 0);
            }
        }
    }
}
