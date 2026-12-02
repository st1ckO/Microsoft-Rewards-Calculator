package com.github.st1cko.Model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Quest {
    private StringProperty title = new SimpleStringProperty();
    private ObjectProperty<QuestFrequency> frequency = new SimpleObjectProperty<>();
    private IntegerProperty pointsPerClaim = new SimpleIntegerProperty();
    private IntegerProperty daysNeededToComplete = new SimpleIntegerProperty();
    private BooleanProperty isClaimedDaily = new SimpleBooleanProperty();
    private IntegerProperty daysClaimed = new SimpleIntegerProperty(0);
    private BooleanProperty isClaimed = new SimpleBooleanProperty();

    public Quest(String title, QuestFrequency frequency, int pointsPerClaim, int daysNeededToComplete, boolean isClaimedDaily, boolean isClaimed) {
        this.title.set(title);
        this.frequency.set(frequency);
        this.pointsPerClaim.set(pointsPerClaim);
        this.daysNeededToComplete.set(daysNeededToComplete);
        this.isClaimedDaily.set(isClaimedDaily);
        this.isClaimed.set(isClaimed);
    }

    // TODO: For UI, make sure that a "ClaimedDaily" object set the days claimed.
    public void setDaysClaimed(int value) throws IllegalArgumentException {
        if (value < 0 || value > 7) {
            throw new IllegalArgumentException("Value must be between 0 (inclusive) and 7 (inclusive).");
        }

        this.daysClaimed.set(value);
    }
}
