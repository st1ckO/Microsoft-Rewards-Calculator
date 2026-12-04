package com.github.st1cko.model;

public interface Trackable {
    int getPoints();

    //** Uses getPoints() when called on Non-Streak(Quest) objects.*/
    default int getPoints(int index) {
        return getPoints();
    }

    int getDaysClaimed();
}
