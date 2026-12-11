package com.github.st1cko.view.components.forms;

import java.util.ArrayList;
import java.util.List;

import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.model.User;
import com.github.st1cko.view.components.helpers.FormFields;

import javafx.scene.Node;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class MonthlyBonusAddForm implements Form {
    private final User user;
    private final VBox root = new VBox(10);

    private final TextField titleField = new TextField();
    
    private final int MIN = 1;
    private final int MAX_POINTS = 10000;
    private final Spinner<Integer> pointsField = new Spinner<>(MIN, MAX_POINTS, MIN);

    public MonthlyBonusAddForm(User user) {
        // TODO: Apply CSS
        this.user = user;

        root.getChildren().addAll(
            FormFields.create("Monthly Bonus Title", titleField),
            FormFields.create("Points", pointsField)
        );
    }

    @Override
    public Node getView() {
        return root;
    }

    @Override
    public void save() {
        String title = titleField.getText();
        int points = pointsField.getValue();
        user.addMonthlyBonus(new MonthlyBonus(title, points));        
    }

    @Override
    public List<String> validateInput() {
        List<String> feedback = new ArrayList<>();

        feedback.addAll(FormFields.validateTitle(titleField.getText()));
        feedback.addAll(FormFields.validateIntInput("Points", pointsField.getValue(), MIN, MAX_POINTS));

        return feedback;
    }
}
