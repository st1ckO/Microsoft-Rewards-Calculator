package com.github.st1cko.Model;

import java.util.ArrayList;
import java.util.List;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class UserProfile {
    private IntegerProperty stampCountBonus = new SimpleIntegerProperty();
    private ObservableList<Streak> streaks = FXCollections.observableArrayList();
    private ObservableList<Quest> quests = FXCollections.observableArrayList();
    private ObservableList<MonthlyBonus> monthlyBonuses = FXCollections.observableArrayList();

    public void addStreak(Streak streak) {
        streaks.add(streak);
    }
}
