package com.github.st1cko.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Quest implements PointSource {
    private final StringProperty title = new SimpleStringProperty();
    private final ObjectProperty<QuestFrequency> frequency = new SimpleObjectProperty<>();
    private final IntegerProperty points = new SimpleIntegerProperty();
    private final BooleanProperty isClaimedDaily = new SimpleBooleanProperty();

    //! Should only be 0 or true for weeklyQuestClaimedDaily
    private final IntegerProperty daysNeededToComplete = new SimpleIntegerProperty(); //! Must inform user that this should be total and not remaining days.
    private final IntegerProperty daysClaimed = new SimpleIntegerProperty(); 

    public Quest(String title, QuestFrequency frequency, int points, boolean isClaimedDaily, int daysNeededToComplete, int daysClaimed) {
        setTitle(title);
        setFrequency(frequency);
        setPoints(points);
        setIsClaimedDaily(isClaimedDaily);
        setDaysNeededToComplete(daysNeededToComplete);
        setDaysClaimed(daysClaimed);
    }

    // Assumes that today is considered as done
    public static Quest oneTimeQuest(String title, int points, int daysNeededToComplete, int daysDone) {
        return new Quest(title, QuestFrequency.ONE_TIME, points, false, daysNeededToComplete, daysDone);
    }

    // Assumes that today is considered as done. The 15 point quest (total of 30) every week is counted here. RESETS EVERY MONDAY
    public static Quest weeklyQuestClaimedOnce(String title, int points, int daysNeededToComplete, int daysDone) {
        return new Quest(title, QuestFrequency.WEEKLY, points, false, daysNeededToComplete, daysDone);
    }

    // For something like the 5 point quests daily, it is assumed that the past days were already claimed. 
    public static Quest weeklyQuestClaimedDaily(String title, int points, int daysClaimed) {
        return new Quest(title, QuestFrequency.WEEKLY, points, true, 7, daysClaimed);
    }

    // Assumes that today is considered as done
    public static Quest montlhyQuest(String title, int points, int daysNeededToComplete, int daysDone) {
        return new Quest(title, QuestFrequency.MONTHLY, points, false, daysNeededToComplete, daysDone);
    }

    // Setters
    public void setTitle(String title) {
        this.title.set(title);
    }

    public void setFrequency(QuestFrequency frequency) {
        this.frequency.set(frequency);
    }

    public void setPoints(int points) {
        this.points.set(points);
    }

    public void setDaysNeededToComplete(int days) {
        this.daysNeededToComplete.set(days);
    }

    public void setIsClaimedDaily(boolean isClaimedDaily) {
        this.isClaimedDaily.set(isClaimedDaily);
    }

    public void setDaysClaimed(int days) {
        this.daysClaimed.set(days);
    }

    // Getters
    @Override 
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

    @Override 
    public int getPoints() {
        return points.get();
    }

    public IntegerProperty pointsProperty() {
        return points;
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

    @Override 
    public int getDaysClaimed() {
        return daysClaimed.get();
    }

    public IntegerProperty daysClaimedProperty() {
        return daysClaimed;
    }
}
