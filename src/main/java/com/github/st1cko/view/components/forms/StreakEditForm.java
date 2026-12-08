package com.github.st1cko.view.components.forms;

import java.util.ArrayList;
import java.util.List;

import com.github.st1cko.model.Streak;
import com.github.st1cko.view.components.helpers.FormFields;

import javafx.scene.Node;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class StreakEditForm implements Form {
    private final Streak streak;
    private final VBox root = new VBox(10);

    private final TextField titleField = new TextField();

    private final int MIN = 1;
    private final int MAX_DAYS = 7;
    private final int MAX_POINTS = 1000;
    private final Spinner<Integer> daysClaimedField;
    private final List<Spinner<Integer>> pointFields = new ArrayList<>();

    public StreakEditForm(Streak streak) {
        // TODO: Apply CSS
        this.streak = streak;

        titleField.setText(streak.getTitle());
        daysClaimedField = new Spinner<>(MIN, MAX_DAYS, streak.getDaysClaimed());
        
        root.getChildren().add(FormFields.create("Streak Title", titleField));
        root.getChildren().add(FormFields.createPointsSection(streak.getPointsList(), pointFields, MIN, MAX_POINTS, true));
        root.getChildren().add(FormFields.create("Days Claimed (1-7)", daysClaimedField, "Assumes this task is done for today"));
    }

    @Override
    public Node getView() {
        return root;
    }

    @Override
    public void save() {
        streak.setTitle(titleField.getText());
        List<Integer> points = new ArrayList<>();

        for (Spinner<Integer> field : pointFields) {
            points.add(field.getValue());
        }

        streak.setPoints(points);
        streak.setDaysClaimed(daysClaimedField.getValue());
    }

    @Override
    public List<String> validateInput() {
        List<String> feedback = new ArrayList<>();

        feedback.addAll(FormFields.validateTitle(titleField.getText()));

        for (Spinner<Integer> pointField : pointFields) {
            List<String> pointFeedback = FormFields.validateIntInput("Points", pointField.getValue(), MIN, MAX_POINTS);

            if (!pointFeedback.isEmpty()) {
                feedback.addAll(feedback);
                break;
            }
        }

        feedback.addAll(FormFields.validateIntInput("Days Claimed", daysClaimedField.getValue(), MIN, MAX_DAYS));

        return feedback;
    }
}
