package com.github.st1cko.Model;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;

public class Streak {
    private final ObjectProperty<int[]> points = new SimpleObjectProperty<>();
    private final IntegerProperty daysClaimed = new SimpleIntegerProperty();
    private final BooleanProperty isTodayClaimed = new SimpleBooleanProperty();

    public Streak(int[] points, int daysClaimed, boolean isTodayClaimed) {
        this.points.set(points.clone());
        this.daysClaimed.set(daysClaimed);
        this.isTodayClaimed.set(isTodayClaimed);
    }
}
