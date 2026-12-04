package com.github.st1cko.model;

import java.time.LocalDateTime;

public class History {
    private TreeNode root;
    private LocalDateTime createdAt;
    private int startingPoints;
    private int targetPoints;
    private int totalPointsCalculated;

    public History(TreeNode root, LocalDateTime createdAt, int startingPoints, int targetPoints, int totalPointsCalculated) {
        this.root = root;
        this.createdAt = createdAt;
        this.startingPoints = startingPoints;
        this.targetPoints = targetPoints;
        this.totalPointsCalculated = totalPointsCalculated;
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
}
