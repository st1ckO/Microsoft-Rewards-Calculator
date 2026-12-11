package com.github.st1cko.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class History {
    private int id;
    private final TreeNode root;
    private final LocalDateTime createdAt;
    private final int startingPoints;
    private final int targetPoints;
    private final int totalPointsGained;
    private final LocalDate targetReachedDate;

    public History(TreeNode root, LocalDateTime createdAt, int startingPoints, int targetPoints, int totalPointsGained, LocalDate targetReachedDate) {
        this.root = root;
        this.createdAt = createdAt;
        this.startingPoints = startingPoints;
        this.targetPoints = targetPoints;
        this.totalPointsGained = totalPointsGained;
        this.targetReachedDate = targetReachedDate;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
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

    public int getTotalPointsGained() {
        return totalPointsGained;
    }

    public LocalDate getTargetReachedDate() {
        return targetReachedDate;
    }

}
