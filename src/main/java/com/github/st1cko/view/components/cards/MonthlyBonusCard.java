package com.github.st1cko.view.components.cards;

import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.view.components.helpers.Spacer;

import javafx.beans.binding.Bindings;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MonthlyBonusCard extends VBox {
    private final MonthlyBonus bonus;

    public MonthlyBonusCard(MonthlyBonus bonus) {
        this.bonus = bonus;
        init();
    }

    private void init() {
        // Title and Points Header
        Label title = new Label();
        title.textProperty().bind(bonus.titleProperty());
        title.getStyleClass().add("title-md");

        Label points = new Label();
        
        points.textProperty().bind(Bindings.format("+%,d pts", bonus.pointsProperty()));

        points.getStyleClass().add("mono-md");
        HBox header = new HBox(title, Spacer.get(), points);

        // Monthly Bonus Information
        Label resetInformation = new Label("Resets every 1st of the month");
        resetInformation.getStyleClass().add("body-md");

        getChildren().addAll(header, resetInformation);

        // Layout
        setSpacing(7);
        setPrefSize(400, 30);
    }
}
