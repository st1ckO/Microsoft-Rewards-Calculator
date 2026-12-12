package com.github.st1cko.view.components;

import java.util.ArrayList;
import java.util.List;

import com.github.st1cko.model.User;
import com.github.st1cko.util.CustomActionEvent;
import com.github.st1cko.util.UiUtils;
import com.github.st1cko.view.components.helpers.Spacer;

import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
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
        setHgrow(currentPointsContainer, Priority.ALWAYS);
        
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
        HBox.setMargin(targetDifference, new Insets(12, 0, 0, 0));
        targetPointsBox.setSpacing(5);
        VBox targetPointsContainer = new VBox(targetLabel, targetPointsBox);
        setHgrow(targetPointsContainer, Priority.ALWAYS);

        // Stamp Count
        Label stampLabel = new Label("Stamp Count");
        Label stampCount = new Label();

        stampLabel.getStyleClass().addAll("label-md", "text-secondary");
        stampCount.getStyleClass().addAll("mono-sm", "text-primary");
        stampCount.textProperty().bind(Bindings.format("%d / 12 stamps", user.stampCountProperty()));
        
        HBox stampHeader = new HBox(stampLabel, stampCount);
        stampHeader.setSpacing(125);

        createCircles();
        updateFilled();
        user.stampCountProperty().addListener((obs, oldVal, newVal) -> {
            updateFilled();
        });

        stampCircles.setSpacing(2);
        VBox stampCountContainer = new VBox(stampHeader, Spacer.get(), stampCircles);
        stampCountContainer.setSpacing(2);
        setHgrow(stampCountContainer, Priority.ALWAYS);
        
        HBox nonButtons = new HBox(
            currentPointsContainer, 
            new Separator(Orientation.VERTICAL),
            targetPointsContainer, 
            new Separator(Orientation.VERTICAL),
            stampCountContainer
        );
        nonButtons.setPadding(new Insets(10));
        nonButtons.setSpacing(10);
        setHgrow(nonButtons, Priority.ALWAYS);

        // Buttons
        Button addBtn = new Button("Add Point Source");
        Button editBtn = new Button("Edit");
        Button simulateBtn = new Button("Simulate");

        addBtn.getStyleClass().add("btn-primary");
        simulateBtn.getStyleClass().add("btn-success");

        UiUtils.setDebouncedAction(addBtn, e -> fireEvent(new CustomActionEvent(CustomActionEvent.ADD, null, addBtn)));
        UiUtils.setDebouncedAction(editBtn, e -> fireEvent(new CustomActionEvent(CustomActionEvent.EDIT, user, editBtn)));
        UiUtils.setDebouncedAction(simulateBtn, e -> fireEvent(new CustomActionEvent(CustomActionEvent.SIMULATE, null, simulateBtn)));

        HBox buttons = new HBox(addBtn, editBtn, simulateBtn);
        buttons.setPadding(new Insets(10));
        buttons.setSpacing(10);
        buttons.setAlignment(Pos.CENTER);
        getChildren().addAll(nonButtons, buttons);

        // Layout
        getStyleClass().add("streak-day-cell");
        setAlignment(Pos.CENTER);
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
