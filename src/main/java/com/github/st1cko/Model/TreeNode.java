package com.github.st1cko.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class TreeNode {
    private String displayText;
    private int points;
    private LocalDateTime createdAt;
    private List<TreeNode> children;

    public TreeNode(String displayText, int points, LocalDateTime createdAt, List<TreeNode> children) {
        this.displayText = displayText;
        this.points = points;
        this.createdAt = createdAt;
        this.children = children;
    }

    // Root Factory
    public static TreeNode root(String displayText, int points, List<TreeNode> children) {
        return new TreeNode(displayText, points, LocalDateTime.now(), children);
    }

    // Child Constructor
    public TreeNode(String displayText, int points, List<TreeNode> children) {
        this(displayText, points, null, children);
    }

    // Leaf Constructor
    public TreeNode(String displayText, int points) {
        this(displayText, points, null, List.of());
    }

    public String getDisplayText() {
        return displayText;
    }

    public int getPoints() {
        return points;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<TreeNode> getChildren() {
        return children;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void add(TreeNode child) {
        children.add(child);
    }

    public void addPoints(int points) {
        this.points += points;
    }
}
