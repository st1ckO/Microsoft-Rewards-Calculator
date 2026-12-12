package com.github.st1cko.view.components.cards;

import com.github.st1cko.model.Quest;
import com.github.st1cko.view.components.helpers.Spacer;

import javafx.beans.binding.Bindings;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class QuestCard extends VBox {
    private final Quest quest;

    public QuestCard(Quest quest) {
        this.quest = quest;
        init();
    }

    private void init() {
        // Title and Points Header
        Label title = new Label();
        title.textProperty().bind(quest.titleProperty());
        title.getStyleClass().add("title-md");

        Label points = new Label();

        points.textProperty().bind(
            Bindings.when(quest.isClaimedDailyProperty())
                .then(Bindings.format("+%,d pts", quest.pointsProperty().multiply(7)))
                .otherwise(Bindings.format("+%,d pts", quest.pointsProperty()))
        );
        
        points.getStyleClass().add("mono-md");
        HBox header = new HBox(title, Spacer.get(), points);

        // Quest information
        Label frequency = new Label(frequencyText());
        frequency.getStyleClass().add("body-md");
        Label progress = new Label();
        progress.getStyleClass().add("body-md");

        progress.textProperty().bind(
            Bindings.when(quest.isClaimedDailyProperty())
                .then(Bindings.format("Days Claimed: %d/%d (%d points) ", quest.daysClaimedProperty(), quest.daysNeededToCompleteProperty(), quest.pointsProperty().multiply(quest.daysClaimedProperty())))
                .otherwise(Bindings.format("Days Claimed: %d/%d", quest.daysClaimedProperty(), quest.daysNeededToCompleteProperty()))
        );

        getChildren().addAll(header, frequency, progress);

        // Layout
        setSpacing(7);
        setPrefSize(400, 50);
    }

    private String frequencyText() {
        return switch (quest.getFrequency()) {
            case ONE_TIME -> "One-Time Quest (Doesn't reset)";
            case MONTHLY -> "Monthly Quest (Resets every 1st of the month)";
            case WEEKLY -> quest.isClaimedDaily()
                ? "Weekly Quest (Claimed daily)"
                : "Weekly Quest (Resets every monday)";
        };
    }
}
