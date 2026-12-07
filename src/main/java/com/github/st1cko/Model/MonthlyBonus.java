package com.github.st1cko.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

//! Assumes that it's already claimed if date is past first of the month.
// TODO: Show the assumption in a hoverable.
public class MonthlyBonus implements PointSource {
    private final StringProperty title = new SimpleStringProperty();
    private final IntegerProperty points = new SimpleIntegerProperty(); 

    public MonthlyBonus(String title, int points, boolean isClaimed) {
        setTitle(title);
        setPoints(points);
    }

    public void setTitle(String title) {
        this.title.set(title);
    }

    public void setPoints(int points) {
        this.points.set(points);
    }

    @Override 
    public String getTitle() {
        return title.get();
    }

    public StringProperty titleProperty() {
        return title;
    }

    @Override 
    public int getPoints() {
        return points.get();
    }

    public IntegerProperty pointsProperty() {
        return points;
    }
}
