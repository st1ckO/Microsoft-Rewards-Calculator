package com.github.st1cko.Model;

import java.util.ArrayList;
import java.util.List;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class UserProfile {
    private final IntegerProperty stampCountBonus = new SimpleIntegerProperty();
    private final ObservableList<Streak> streaks = FXCollections.observableArrayList();
    private final ObservableList<Quest> quests = FXCollections.observableArrayList();
    private final ObservableList<MonthlyBonus> monthlyBonuses = FXCollections.observableArrayList();

    // Setters
    public void setStampCount(int count) {
        stampCountBonus.set(count);
    }

    public void addStreak(Streak streak) {
        streaks.add(streak);
    }

    public void addQuest(Quest quest) {
        quests.add(quest);
    }

    public void addMonthlyBonus(MonthlyBonus monthlyBonus) {
        monthlyBonuses.add(monthlyBonus);
    }

    // Getters
    public int getStampCount() {
        return stampCountBonus.get();
    }

    public IntegerProperty stampCountProperty() {
        return stampCountBonus;
    }

    public ObservableList<Streak> getStreaks() {
        return streaks;
    }

    public ObservableList<Quest> getQuests() {
        return quests;
    }

    public ObservableList<MonthlyBonus> getMonthlyBonuses() {
        return monthlyBonuses;
    }

}
