package com.github.st1cko.model;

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
    private final BooleanProperty isClaimedDaily = new SimpleBooleanProperty();

    //! Should only be 0 or true for weeklyQuestClaimedDaily
    private final IntegerProperty daysNeededToComplete = new SimpleIntegerProperty(); 
    private final BooleanProperty isClaimed = new SimpleBooleanProperty();  
    private final IntegerProperty daysClaimed = new SimpleIntegerProperty(); 

    public Quest(String title, QuestFrequency frequency, int pointsPerClaim, boolean isClaimedDaily, int daysNeededToComplete, boolean isClaimed, int daysClaimed) {
        setTitle(title);
        setFrequency(frequency);
        setPointsPerClaim(pointsPerClaim);
        setIsClaimedDaily(isClaimedDaily);
        setDaysNeededToComplete(daysNeededToComplete);
        setIsClaimed(isClaimed);
        setDaysClaimed(daysClaimed);
    }

    // TODO: Should probably show the assumptions in a hoverable information component.
    // Assumes that today is considered as done
    public static Quest oneTimeQuest(String title, int pointsPerClaim, int daysNeededToComplete, boolean isClaimed, int daysDone) {
        return new Quest(title, QuestFrequency.ONE_TIME, pointsPerClaim, false, daysNeededToComplete, isClaimed, daysDone);
    }

    // Assumes that today is considered as done. The 15 point quest (total of 30) every week is counted here. RESETS EVERY MONDAY
    public static Quest weeklyQuestClaimedOnce(String title, int pointsPerClaim, int daysNeededToComplete, boolean isClaimed, int daysDone) {
        return new Quest(title, QuestFrequency.WEEKLY, pointsPerClaim, false, daysNeededToComplete, isClaimed, daysDone);
    }

    // For something like the 5 point quests daily, it is assumed that the past days were already claimed. 
    public static Quest weeklyQuestClaimedDaily(String title, int pointsPerClaim) {
        return new Quest(title, QuestFrequency.WEEKLY, pointsPerClaim, true, 0, true, 0);
    }

    // Assumes that today is considered as done
    public static Quest montlhyQuest(String title, int pointsPerClaim, int daysNeededToComplete, boolean isClaimed, int daysDone) {
        return new Quest(title, QuestFrequency.MONTHLY, pointsPerClaim, false, daysNeededToComplete, isClaimed, daysDone);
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
