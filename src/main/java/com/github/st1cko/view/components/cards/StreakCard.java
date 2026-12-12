package com.github.st1cko.view.components.cards;

import com.github.st1cko.model.Streak;
import com.github.st1cko.view.components.helpers.Spacer;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.IntegerBinding;
import javafx.beans.binding.ObjectBinding;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class StreakCard extends VBox{
    private final Streak streak;

    public StreakCard(Streak streak) {
        this.streak = streak;
        init();
    }

    private void init() {
        // Title and Points
        Label title = new Label();
        Label totalPoints = new Label();

        IntegerBinding sumBinding = Bindings.createIntegerBinding(this::getTotalPoints, streak.getPointsList());
        totalPoints.textProperty().bind(Bindings.format("+%,d pts", sumBinding));
        totalPoints.getStyleClass().add("mono-md");
        title.textProperty().bind(streak.titleProperty());
        title.getStyleClass().add("title-md");
        
        HBox header = new HBox(title, Spacer.get(), totalPoints);

        // HBox storing each day container
        HBox cellsContainer = new HBox();
        cellsContainer.setSpacing(5);

        for (int i = 0; i < 7; i++) {
            VBox cell = new VBox();
            cell.getStyleClass().add("streak-day-cell");
            cell.setPrefSize(65, 30);

            final int index = i;

            ObjectBinding<Integer> pointsBinding = Bindings.valueAt(streak.getPointsList(), index);

            Label day = new Label("Day " + (index + 1));
            Label points = new Label();

            day.getStyleClass().add("mono-sm");
            points.getStyleClass().add("mono-sm");
            points.textProperty().bind(pointsBinding.asString());

            cell.getChildren().addAll(day, points);
            cellsContainer.getChildren().add(cell);
        }

        refreshAllCellStyles(cellsContainer);

        streak.daysClaimedProperty().addListener((obs, oldVal, newVal) -> {
            refreshAllCellStyles(cellsContainer);
        });

        getChildren().addAll(header, cellsContainer);

        // Layout
        setSpacing(10);
        setPrefSize(400, 80);
    }

    private int getTotalPoints() {
        return streak.getPointsList().stream().mapToInt(Integer::intValue).sum();
    }

    private void refreshAllCellStyles(HBox cellsContainer) {
    for (int i = 0; i < 7; i++) {
        Node cell = cellsContainer.getChildren().get(i);
        updateCellStyle(cell, i + 1);
    }
}

    private void updateCellStyle(Node cell, int day) {
        cell.getStyleClass().removeAll("completed", "active");

        if (day == streak.getDaysClaimed()) {
            cell.getStyleClass().add("active");
        } else if (day < streak.getDaysClaimed()) {
            cell.getStyleClass().add("completed");
        }
    }
}
