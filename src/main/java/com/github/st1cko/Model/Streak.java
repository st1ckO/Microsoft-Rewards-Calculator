package com.github.st1cko.model;

import java.util.List;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Streak {
    private final ObservableList<Integer> points = FXCollections.observableArrayList();
    private final IntegerProperty daysClaimed = new SimpleIntegerProperty();

    public Streak(List<Integer> points, int daysClaimed) {
        setPoints(points);
        setDaysClaimed(daysClaimed);
    }

    // Setters
    public void setPoints(List<Integer> points) {
        this.points.setAll(points);    
    }

    public void setDaysClaimed(int days) {
        daysClaimed.set(days);
    }

    // Getters
    public ObservableList<Integer> getPoints() {
        return points;
    }

    public int getDaysClaimed() {
        return daysClaimed.get();
    }

    public IntegerProperty daysClaimedProperty() {
        return daysClaimed;
    }
}
