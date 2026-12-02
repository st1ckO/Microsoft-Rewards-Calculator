package com.github.st1cko.Model;

public class Quest {
    private String title;
    private QuestFrequency frequency;
    private int pointsPerClaim;
    private int daysNeededToComplete;
    private boolean isClaimedDaily;
    private int daysClaimed = 0;
    private boolean isClaimed;

    public Quest(String title, QuestFrequency frequency, int pointsPerClaim, int daysNeededToComplete, boolean isClaimedDaily, boolean isClaimed) {
        this.title = title;
        this.frequency = frequency;
        this.pointsPerClaim = pointsPerClaim;
        this.daysNeededToComplete = daysNeededToComplete;
        this.isClaimedDaily = isClaimedDaily;
        this.isClaimed = isClaimed;
    }

    // TODO: For UI, make sure that a "ClaimedDaily" object set the days claimed.
    public void setDaysClaimed(int value) throws IllegalArgumentException {
        if (value < 0 || value > 7) {
            throw new IllegalArgumentException("Value must be between 0 (inclusive) and 7 (inclusive).");
        }

        this.daysClaimed = value;
    }
}
