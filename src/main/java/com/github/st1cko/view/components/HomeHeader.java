package com.github.st1cko.view.components;

import java.util.ArrayList;
import java.util.List;

import com.github.st1cko.model.User;
import com.github.st1cko.util.ButtonActionEvent;
import com.github.st1cko.util.UiUtils;
import com.github.st1cko.view.components.helpers.Spacer;

import javafx.beans.binding.Bindings;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class HomeHeader extends HBox {
    private User user;
    private HBox stampCircles;
    private List<Label> circles;

    public HomeHeader(User user) {
        this.user = user;
        stampCircles = new HBox();
        circles = new ArrayList<>();
        init();
    }

    private void init() {
        // Current Points
        Label currentLabel = new Label("Current Points");
        Label currentPoints = new Label();

        currentLabel.getStyleClass().addAll("label-md", "text-secondary");
        currentPoints.getStyleClass().add("headline-lg");
        currentPoints.textProperty().bind(Bindings.format("%,d pts", user.currentPointsProperty()));

        VBox currentPointsContainer = new VBox(currentLabel, currentPoints);
        
        // Target Points
        Label targetLabel = new Label("Target Points");
        Label targetPoints = new Label();
        Label targetDifference = new Label();

        targetLabel.getStyleClass().addAll("label-md", "text-secondary");
        targetPoints.getStyleClass().add("headline-lg");
        targetDifference.getStyleClass().add("mono-sm");

        targetPoints.textProperty().bind(Bindings.format("%,d pts", user.targetPointsProperty()));
        targetDifference.textProperty().bind(Bindings.format("%,d pts left", Bindings.subtract(user.targetPointsProperty(), user.currentPointsProperty())));

        HBox targetPointsBox = new HBox(targetPoints, targetDifference);
        VBox targetPointsContainer = new VBox(targetLabel, targetPointsBox);

        // Stamp Count
        Label stampLabel = new Label("Stamp Count");
        Label stampCount = new Label();

        stampLabel.getStyleClass().addAll("label-md", "text-secondary");
        stampCount.getStyleClass().addAll("mono-sm", "text-primary");
        stampCount.textProperty().bind(Bindings.format("%d / 12 stamps", user.stampCountProperty()));
        
        HBox stampHeader = new HBox(stampLabel, Spacer.get(), stampCount);

        createCircles();
        updateFilled();
        user.stampCountProperty().addListener((obs, oldVal, newVal) -> {
            updateFilled();
        });

        VBox stampCountContainer = new VBox(stampHeader, stampCircles);
        HBox nonButtons = new HBox(currentPointsContainer, targetPointsContainer, stampCountContainer);

        // Buttons
        Button addBtn = new Button("Add Point Source");
        Button editBtn = new Button("Edit");
        Button simulateBtn = new Button("Simulate");

        addBtn.getStyleClass().add("btn-primary");
        simulateBtn.getStyleClass().add("btn-success");

        UiUtils.setDebouncedAction(addBtn, e -> fireEvent(new ButtonActionEvent(ButtonActionEvent.ADD, null)));
        UiUtils.setDebouncedAction(editBtn, e -> fireEvent(new ButtonActionEvent(ButtonActionEvent.EDIT, user)));
        UiUtils.setDebouncedAction(simulateBtn, Duration.millis(5000), e -> fireEvent(new ButtonActionEvent(ButtonActionEvent.SIMULATE, null)));

        HBox buttons = new HBox(addBtn, editBtn, simulateBtn);
        getChildren().addAll(nonButtons, buttons);
        getStyleClass().add("streak-day-cell");
    }

    private void createCircles() {
        for (int i = 0; i < 12; i++) {
            Label circle = new Label("✓");
            circle.getStyleClass().add("stamp-dot");
            circles.add(circle);
            stampCircles.getChildren().add(circle);
        }
    }

    private void updateFilled() {
        for (Label label : circles) {
            label.getStyleClass().remove("filled");
        }

        for (int i = 0; i < user.getStampCount(); i++) {
            circles.get(i).getStyleClass().add("filled");
        }
    }
}
