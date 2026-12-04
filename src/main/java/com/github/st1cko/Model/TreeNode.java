package com.github.st1cko.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class TreeNode {
    private String displayText;
    private int points;
    private List<TreeNode> children;

    public TreeNode(String displayText, int points, List<TreeNode> children) {
        this.displayText = displayText;
        this.points = points;
        this.children = children;
    }

    // Leaf Constructor
    public TreeNode(String displayText, int points) {
        this(displayText, points, List.of());
    }

    public String getDisplayText() {
        return displayText;
    }

    public int getPoints() {
        return points;
    }

    public List<TreeNode> getChildren() {
        return children;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void add(TreeNode child) {
        children.add(child);
        points += child.getPoints();
    }

    public boolean isEmpty() {
        return children.isEmpty();
    }
}
