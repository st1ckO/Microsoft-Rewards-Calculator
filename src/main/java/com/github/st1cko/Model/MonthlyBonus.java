package com.github.st1cko.Model;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class MonthlyBonus {
    private IntegerProperty points = new SimpleIntegerProperty();
    private BooleanProperty isClaimed = new SimpleBooleanProperty();

    public MonthlyBonus(int points, boolean isClaimed) {
        this.points.set(points);
        this.isClaimed.set(isClaimed);
    }
}
