package com.github.st1cko.view.components;

import com.github.st1cko.controller.HomeController;
import com.github.st1cko.model.Quest;
import com.github.st1cko.model.QuestFrequency;

import javafx.beans.binding.Bindings;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class QuestCard extends VBox {
    private final Quest quest;

    public QuestCard(Quest quest) {
        this.quest = quest;
    }

    public Parent getCard() {
        // Title and Points Header
        Label title = new Label();
        title.textProperty().bind(quest.titleProperty());
        title.getStyleClass().add("title-md");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label points = new Label();
        
        if (quest.isClaimedDaily()) {
            points.textProperty().bind(Bindings.format("+%d pts", quest.pointsProperty().multiply(7)));
        } else {
            points.textProperty().bind(Bindings.format("+%d pts", quest.pointsProperty()));
        }

        points.getStyleClass().add("mono-md");
        HBox header = new HBox();
        header.getChildren().addAll(title, spacer, points);

        // Quest information
        Label frequency = new Label(frequencyText());
        frequency.getStyleClass().add("body-sm");
        Label progress = new Label();
        progress.getStyleClass().add("body-sm");
        
        if (quest.isClaimedDaily()) {
            progress.textProperty().bind(Bindings.format("Days Claimed: %d/%d (%d points) ", quest.daysClaimedProperty(), quest.daysNeededToCompleteProperty(), quest.pointsProperty().multiply(quest.daysClaimedProperty())));
        } else {
            progress.textProperty().bind(Bindings.format("Days Claimed: %d/%d", quest.daysClaimedProperty(), quest.daysNeededToCompleteProperty()));
        }

        getChildren().addAll(header, frequency, progress);
        return this;
    }

    private String frequencyText() {
        QuestFrequency frequency = quest.getFrequency();

        if (frequency == QuestFrequency.ONE_TIME) {
            return "One-Time Quest (Doesn't reset)";
        } else if (frequency == QuestFrequency.MONTHLY) {
            return "Monthly Quest (Resets every 1st of the month)";
        } else if (quest.isClaimedDaily()) {
            return "Weekly Quest (Claimed daily)";
        } else {
            return "Weekly Quest (Resets every monday)";
        }
    }
}
