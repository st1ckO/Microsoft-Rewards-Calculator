package com.github.st1cko.model;

import java.util.List;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Streak implements PointSource {
    private final StringProperty title = new SimpleStringProperty();
    private final ObservableList<Integer> points = FXCollections.observableArrayList();
    private final IntegerProperty daysClaimed = new SimpleIntegerProperty(); //! Must be at least one since we assume that today is already claimed

    public Streak(String title, List<Integer> points, int daysClaimed) {
        setTitle(title);
        setPoints(points);
        setDaysClaimed(daysClaimed);
    }

    // Setters
    public void setTitle(String title) {
        this.title.set(title);
    }

    public void setPoints(List<Integer> points) {
        this.points.setAll(points);    
    }

    public void setDaysClaimed(int days) {
        daysClaimed.set(days);
    }

    // Getters
    @Override 
    public String getTitle() {
        return title.get();
    }

    public StringProperty titleProperty() {
        return title;
    }
    
    public ObservableList<Integer> getPointsList() {
        return points;
    }
    
    @Override 
    public int getPoints(int index) {
        return points.get(index);
    }

    @Override
    public int getPoints() {
        return points.get(0);
    }

    @Override 
    public int getDaysClaimed() {
        return daysClaimed.get();
    }

    public IntegerProperty daysClaimedProperty() {
        return daysClaimed;
    }
}
