package com.github.st1cko.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class History {
    private final TreeNode root;
    private final LocalDateTime createdAt;
    private final int startingPoints;
    private final int targetPoints;
    private final int totalPointsCalculated;
    private final LocalDate targetReachedDate;

    public History(TreeNode root, LocalDateTime createdAt, int startingPoints, int targetPoints, int totalPointsCalculated, LocalDate targetReachedDate) {
        this.root = root;
        this.createdAt = createdAt;
        this.startingPoints = startingPoints;
        this.targetPoints = targetPoints;
        this.totalPointsCalculated = totalPointsCalculated;
        this.targetReachedDate = targetReachedDate;
    }

    public TreeNode getRoot() {
        return root;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public int getStartingPoints() {
        return startingPoints;
    }

    public int getTargetPoints() {
        return targetPoints;
    }

    public int getTotalPointsCalculated() {
        return totalPointsCalculated;
    }

    public LocalDate getTargetReachedDate() {
        return targetReachedDate;
    }
}
