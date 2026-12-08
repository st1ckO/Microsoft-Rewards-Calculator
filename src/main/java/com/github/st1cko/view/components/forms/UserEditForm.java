package com.github.st1cko.view.components.forms;

import java.util.ArrayList;
import java.util.List;

import com.github.st1cko.model.User;
import com.github.st1cko.view.components.helpers.FormFields;

import javafx.scene.Node;
import javafx.scene.control.Spinner;
import javafx.scene.layout.VBox;

public class UserEditForm implements Form {
    private final User user;
    private final VBox root = new VBox(10);

    private final int MIN_ZERO = 0;
    private final int MIN_ONE = 1;
    private final int CURRENT_MAX = 9999999;
    private final int TARGET_MAX = 10000000;
    private final int STAMP_MAX = 12;
    private final Spinner<Integer> currentPointsField;
    private final Spinner<Integer> targetPointsField;
    private final Spinner<Integer> stampCountField;

    public UserEditForm(User user) {
        // TODO: Apply CSS
        this.user = user;
        
        currentPointsField = new Spinner<>(MIN_ZERO, CURRENT_MAX, user.getCurrentPoints());
        targetPointsField = new Spinner<>(MIN_ONE, TARGET_MAX, user.getTargetPoints());
        stampCountField = new Spinner<>(MIN_ZERO, STAMP_MAX, user.getStampCount());

        currentPointsField.getValueFactory().setValue(user.getCurrentPoints());
        targetPointsField.getValueFactory().setValue(user.getTargetPoints());
        stampCountField.getValueFactory().setValue(user.getStampCount());

        FormFields.makeIntegerOnlyAndLimitToMax(currentPointsField);
        FormFields.makeIntegerOnlyAndLimitToMax(targetPointsField);
        FormFields.makeIntegerOnlyAndLimitToMax(stampCountField);

        root.getChildren().addAll(
                FormFields.create("Current Points", currentPointsField),
                FormFields.create("Target Points", targetPointsField),
                FormFields.create("Stamp Count (1000 pts Bonus)", stampCountField, "Assumes all the streaks are done for today.")
        );
    }

    @Override
    public Node getView() {
        return root;
    }

    @Override
    public void save() {
        user.setCurrentPoints(currentPointsField.getValue());
        user.setTargetPoints(targetPointsField.getValue());
        user.setStampCount(stampCountField.getValue());
    }

    @Override
    public List<String> validateInput() {
        List<String> feedback = new ArrayList<>();
        
        feedback.addAll(FormFields.validateIntInput("Current Points", currentPointsField.getValue(), MIN_ZERO, CURRENT_MAX));
        feedback.addAll(FormFields.validateIntInput("Target Points", targetPointsField.getValue(), MIN_ONE, TARGET_MAX));
        feedback.addAll(FormFields.validateIntInput("Stamp Count", stampCountField.getValue(), MIN_ZERO, STAMP_MAX));
        
        feedback.addAll(FormFields.assertGreaterThan(
            targetPointsField.getValue(), 
            currentPointsField.getValue(), 
            "Target Points", 
            "Current Points"
        ));

        return feedback;
    }
}
