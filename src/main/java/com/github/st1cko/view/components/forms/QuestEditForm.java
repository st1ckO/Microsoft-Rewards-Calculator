package com.github.st1cko.view.components.forms;

import java.util.ArrayList;
import java.util.List;

import com.github.st1cko.model.Quest;
import com.github.st1cko.model.QuestFrequency;
import com.github.st1cko.view.components.helpers.FormFields;

import javafx.scene.Node;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;        

public class QuestEditForm implements Form {
    private final Quest quest;
    private final VBox root = new VBox(10);

    private final TextField titleField = new TextField();

    private final int MIN = 1;
    private final int MAX_POINTS = 10000;
    private final int MAX_DAYS = 30;
    private final Spinner<Integer> pointsField;
    private final Spinner<Integer> daysClaimedField;
    private final Spinner<Integer> daysNeededField;

    public QuestEditForm(Quest quest) {
        // TODO: Apply CSS
        this.quest = quest;

        titleField.setText(quest.getTitle());
        pointsField = new Spinner<>(MIN, MAX_POINTS, quest.getPoints());
        daysClaimedField = new Spinner<>(MIN, MAX_DAYS, quest.getDaysClaimed());
        daysNeededField = new Spinner<>(MIN, MAX_DAYS, quest.getDaysNeededToComplete());

        String pointsLabel = quest.getFrequency() == QuestFrequency.WEEKLY
                && quest.isClaimedDaily()
                ? "Points Per Day"
                : "Points";

        root.getChildren().addAll(
                FormFields.create("Quest Title", titleField),
                FormFields.create(pointsLabel, pointsField),
                FormFields.create("Days Claimed", daysClaimedField, "Assumes this quest is progressed/claimed for today."),
                FormFields.create("Days Needed to Complete", daysNeededField)
        );
    }

    @Override
    public Node getView() {
        return root;
    }

    @Override
    public void save() {
        quest.setTitle(titleField.getText());
        quest.setPoints(pointsField.getValue());
        quest.setDaysClaimed(daysClaimedField.getValue());
        quest.setDaysNeededToComplete(daysNeededField.getValue());
    }

    @Override
    public List<String> validateInput() {
        List<String> feedback = new ArrayList<>();

        feedback.addAll(FormFields.validateTitle(titleField.getText()));
        feedback.addAll(FormFields.validateIntInput("Points", pointsField.getValue(), MIN, MAX_POINTS));
        feedback.addAll(FormFields.validateIntInput("Days Claimed", daysClaimedField.getValue(), MIN, MAX_DAYS));
        feedback.addAll(FormFields.validateIntInput("Days Needed to Complete", daysNeededField.getValue(), MIN, MAX_DAYS));

        feedback.addAll(FormFields.assertGreaterThanOrEqual(
            daysNeededField.getValue(), 
            daysClaimedField.getValue(), 
            "Days Needed to Complete", 
            "Days Claimed"
        ));

        return feedback;
    }
}
