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
    private final StringProperty title = new SimpleStringProperty();
    private final ObjectProperty<QuestFrequency> frequency = new SimpleObjectProperty<>();
    private final IntegerProperty pointsPerClaim = new SimpleIntegerProperty();
    private final IntegerProperty daysNeededToComplete = new SimpleIntegerProperty();
    private final BooleanProperty isClaimedDaily = new SimpleBooleanProperty();
    private final BooleanProperty isClaimed = new SimpleBooleanProperty();  // Can be used as isTodayClaimed for weekly reset with daily claim.
    private final IntegerProperty daysClaimed = new SimpleIntegerProperty(0);

    public Quest(String title, QuestFrequency frequency, int pointsPerClaim, int daysNeededToComplete, boolean isClaimedDaily, boolean isClaimed) {
        setTitle(title);
        setFrequency(frequency);
        setPointsPerClaim(pointsPerClaim);
        setDaysNeededToComplete(daysNeededToComplete);
        setIsClaimedDaily(isClaimedDaily);
        setIsClaimed(isClaimed);
    }

    // Setters
    public void setTitle(String title) {
        this.title.set(title);
    }

    public void setFrequency(QuestFrequency frequency) {
        this.frequency.set(frequency);
    }

    public void setPointsPerClaim(int points) {
        this.pointsPerClaim.set(points);
    }

    public void setDaysNeededToComplete(int days) {
        this.daysNeededToComplete.set(days);
    }

    public void setIsClaimedDaily(boolean isClaimedDaily) {
        this.isClaimedDaily.set(isClaimedDaily);
    }

    public void setIsClaimed(boolean isClaimed) {
        this.isClaimed.set(isClaimed);
    }

    // TODO: For UI, make sure that a "ClaimedDaily" object set the days claimed and it's validated (7 days max).
    public void setDaysClaimed(int days) {
        this.daysClaimed.set(days);
    }

    // Getters
    public String getTitle() {
        return title.get();
    }

    public StringProperty titleProperty() {
        return title;
    }

    public QuestFrequency getFrequency() {
        return frequency.get();
    }

    public ObjectProperty<QuestFrequency> frequencyProperty() {
        return frequency;
    }

    public int getPointsPerClaim() {
        return pointsPerClaim.get();
    }

    public IntegerProperty pointsPerClaimProperty() {
        return pointsPerClaim;
    }

    public int getDaysNeededToComplete() {
        return daysNeededToComplete.get();
    }

    public IntegerProperty daysNeededToCompleteProperty() {
        return daysNeededToComplete;
    }

    public boolean isClaimedDaily() {
        return isClaimedDaily.get();
    }

    public BooleanProperty isClaimedDailyProperty() {
        return isClaimedDaily;
    }

    public boolean isClaimed() {
        return isClaimed.get();
    }

    public BooleanProperty isClaimedProperty() {
        return isClaimed;
    }

    public int getDaysClaimed() {
        return daysClaimed.get();
    }

    public IntegerProperty daysClaimedProperty() {
        return daysClaimed;
    }
}
