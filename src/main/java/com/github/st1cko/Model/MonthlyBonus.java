package com.github.st1cko.model;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;

//! Assumes that it's already claimed if date is past first of the month.
// TODO: Show the assumption in a hoverable.
public class MonthlyBonus {
    private final IntegerProperty points = new SimpleIntegerProperty(); 

    public MonthlyBonus(int points, boolean isClaimed) {
        setPoints(points);
    }

    public void setPoints(int points) {
        this.points.set(points);
    }

    public int getPoints() {
        return points.get();
    }

    public IntegerProperty pointsProperty() {
        return points;
    }
}
