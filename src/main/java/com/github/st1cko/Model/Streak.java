package com.github.st1cko.Model;

public class Streak {
    private int[] points;
    private int daysClaimed;
    private boolean isTodayClaimed;

    public Streak(int[] points, int daysClaimed, boolean isTodayClaimed) {
        this.points = points.clone();
        this.daysClaimed = daysClaimed;
        this.isTodayClaimed = isTodayClaimed;
    }
}
