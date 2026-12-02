package com.github.st1cko.Model;

import java.util.List;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Streak {
    private final ObservableList<Integer> points = FXCollections.observableArrayList();
    private final IntegerProperty daysClaimed = new SimpleIntegerProperty();
    private final BooleanProperty isTodayClaimed = new SimpleBooleanProperty();

    public Streak(List<Integer> points, int daysClaimed, boolean isClaimed) {
        setPoints(points);
        setDaysClaimed(daysClaimed);
        setIsTodayClaimed(isClaimed);
    }

    // Setters
    public void setPoints(List<Integer> points) {
        this.points.setAll(points);    
    }

    public void setDaysClaimed(int days) {
        daysClaimed.set(days);
    }

    public void setIsTodayClaimed(boolean isClaimed) {
        isTodayClaimed.set(isClaimed);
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

    public boolean isTodayClaimed() {
        return isTodayClaimed.get();
    }

    public BooleanProperty isTodayClaimedProperty() {
        return isTodayClaimed;
    }
}
