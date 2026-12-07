package com.github.st1cko.model;

public interface PointSource {
    String getTitle();
    int getPoints();

    //** Uses getPoints() when called on Non-Streak(Quest) objects.*/
    default int getPoints(int index) {
        return getPoints();
    }

    default int getDaysClaimed() {
        return 1;
    }
}
