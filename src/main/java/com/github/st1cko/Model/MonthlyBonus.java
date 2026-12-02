package com.github.st1cko.Model;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class MonthlyBonus {
    private final IntegerProperty points = new SimpleIntegerProperty();
    private final BooleanProperty isClaimed = new SimpleBooleanProperty();

    public MonthlyBonus(int points, boolean isClaimed) {
        setPoints(points);
        setIsClaimed(isClaimed);
    }

    // Setters
    public void setPoints(int points) {
        this.points.set(points);
    }

    public void setIsClaimed(boolean isClaimed) {
        this.isClaimed.set(isClaimed);
    }

    // Getters
    public int getPoints() {
        return points.get();
    }

    public IntegerProperty pointsProperty() {
        return points;
    }

    public boolean isClaimed() {
        return isClaimed.get();
    }

    public BooleanProperty isClaimedProperty() {
        return isClaimed;
    }
}
