package com.github.st1cko.view.components;

import java.util.function.Consumer;

import com.github.st1cko.controller.HomeController;
import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.model.PointSource;
import com.github.st1cko.model.Streak;

import javafx.beans.binding.Bindings;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class MonthlyBonusCard extends VBox {
    private final MonthlyBonus bonus;

    public MonthlyBonusCard(MonthlyBonus bonus) {
        this.bonus = bonus;
    }

    public Parent getCard() {
        // Title and Points Header
        Label title = new Label();
        title.textProperty().bind(bonus.titleProperty());
        title.getStyleClass().add("title-md");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label points = new Label();
        
        points.textProperty().bind(Bindings.format("+%d pts", bonus.pointsProperty()));

        points.getStyleClass().add("mono-md");
        HBox header = new HBox();
        header.getChildren().addAll(title, spacer, points);

        // Monthly Bonus Information
        Label resetInformation = new Label("Resets every 1st of the month");
        resetInformation.getStyleClass().add("body-sm");

        getChildren().addAll(header, resetInformation);
        return this;
    }
}
