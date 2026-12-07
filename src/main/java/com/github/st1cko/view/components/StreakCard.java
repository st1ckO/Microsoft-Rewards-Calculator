package com.github.st1cko.view.components;

import java.util.function.Consumer;

import com.github.st1cko.model.PointSource;
import com.github.st1cko.model.Streak;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.IntegerBinding;
import javafx.beans.binding.ObjectBinding;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class StreakCard extends VBox{
    private final Streak streak;

    public StreakCard(Streak streak) {
        this.streak = streak;
    }

    public Parent getCard() {
        // Title and Points
        Label title = new Label();
        Label totalPoints = new Label();

        IntegerBinding sumBinding = Bindings.createIntegerBinding(this::getTotalPoints, streak.getPointsList());
        totalPoints.textProperty().bind(Bindings.format("+%d pts", sumBinding));
        totalPoints.getStyleClass().add("mono-md");
        title.textProperty().bind(streak.titleProperty());
        title.getStyleClass().add("title-md");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        HBox header = new HBox();
        header.getChildren().addAll(title, spacer, totalPoints);

        // HBox storing each day container
        HBox cellsContainer = new HBox();

        for (int i = 0; i < 7; i++) {
            VBox cell = new VBox();
            cell.getStyleClass().add("streak-day-cell");

            final int index = i;
            ObjectBinding<Integer> pointsBinding = Bindings.valueAt(streak.getPointsList(), index);

            Label day = new Label("Day " + (index + 1));
            Label points = new Label();

            day.getStyleClass().add("mono-sm");
            points.textProperty().bind(pointsBinding.asString());

            pointsBinding.addListener((obs) -> {
                updateCellStyle(cell, index + 1);
            });

            cell.getChildren().addAll(day, points);
            cellsContainer.getChildren().add(cell);
        }

        getChildren().addAll(header, cellsContainer);
        return this;
    }

    private int getTotalPoints() {
        return streak.getPointsList().stream().mapToInt(Integer::intValue).sum();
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
