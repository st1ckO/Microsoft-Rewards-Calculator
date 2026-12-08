package com.github.st1cko.view.components.forms;

import java.util.ArrayList;
import java.util.List;

import com.github.st1cko.model.Streak;
import com.github.st1cko.model.User;
import com.github.st1cko.view.components.helpers.FormFields;

import javafx.scene.Node;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class StreakAddForm implements Form {
    private final User user;
    private final VBox root = new VBox(10);
    
    private final TextField titleField = new TextField();

    private final int MIN = 1;
    private final int MAX_DAYS = 7;
    private final int MAX_POINTS = 1000;
    private final Spinner<Integer> daysClaimedField = new Spinner<>(MIN, MAX_DAYS, MIN);
    private final List<Spinner<Integer>> pointFields = new ArrayList<>();

    public StreakAddForm(User user) {
        // TODO: Apply CSS
        this.user = user;
        
        root.getChildren().add(FormFields.create("Streak Title", titleField));
        root.getChildren().add(FormFields.createPointsSection(List.of(), pointFields, MIN, MAX_POINTS, false));
        root.getChildren().add(FormFields.create("Days Claimed (1-7)", daysClaimedField, "Assumes this task is done for today"));
    }

    @Override
    public Node getView() {
        return root;
    }

    @Override
    public void save() {
        String title = titleField.getText();
        List<Integer> points = new ArrayList<>();

        for (Spinner<Integer> field : pointFields) {
            points.add(field.getValue());
        }

        int daysClaimed = daysClaimedField.getValue();
        user.addStreak(new Streak(title, points, daysClaimed));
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
