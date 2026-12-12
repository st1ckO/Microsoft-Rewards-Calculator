package com.github.st1cko.view.components.forms;

import java.util.ArrayList;
import java.util.List;

import com.github.st1cko.model.Quest;
import com.github.st1cko.model.User;
import com.github.st1cko.view.components.helpers.FormFields;

import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class QuestAddForm implements Form {
    private final User user;
    private final VBox root = new VBox(10);

    private final int MIN = 1;
    private final int MAX_POINTS = 10000;
    private final int MAX_DAYS = 7;

    private final TextField titleField = new TextField();

    private final Label frequencyLabel = new Label("Quest Frequency: ");
    private final RadioButton rbOneTime = new RadioButton("One-Time");
    private final RadioButton rbWeekly = new RadioButton("Weekly");
    private final RadioButton rbMonthly = new RadioButton("Monthly");
    private final ToggleGroup frequencyGroup = new ToggleGroup();
    private final HBox frequencyContainer = new HBox();

    
    private final CheckBox isClaimedBox = new CheckBox("Claimed Daily");
    private final Spinner<Integer> pointsField = new Spinner<>(MIN, MAX_POINTS, MIN);
    private final Spinner<Integer> daysClaimedField = new Spinner<>(MIN, MAX_DAYS, MIN);
    private final Spinner<Integer> daysNeededField = new Spinner<>(MIN, MAX_DAYS, MIN);

    private final Node daysClaimedBox;
    private final Node daysNeededBox;

    public QuestAddForm(User user) {
        this.user = user;

        frequencyLabel.getStyleClass().add("label-md");
        rbOneTime.getStyleClass().add("body-sm");
        rbWeekly.getStyleClass().add("body-sm");
        rbMonthly.getStyleClass().add("body-sm");

        rbOneTime.setToggleGroup(frequencyGroup);
        rbWeekly.setToggleGroup(frequencyGroup);
        rbMonthly.setToggleGroup(frequencyGroup);
        rbOneTime.setSelected(true);
        frequencyContainer.getChildren().addAll(frequencyLabel, rbOneTime, rbWeekly, rbMonthly);
        frequencyContainer.setSpacing(5);

        isClaimedBox.getStyleClass().add("body-md");
        isClaimedBox.setSelected(false);
        isClaimedBox.setVisible(false);
        isClaimedBox.setManaged(false);

        daysClaimedBox = FormFields.create("Days Claimed", daysClaimedField, "Assumes this quest is progressed/claimed for today.");
        daysNeededBox = FormFields.create("Days Needed to Complete", daysNeededField);

        root.getChildren().addAll(
                FormFields.create("Quest Title", titleField),
                frequencyContainer,
                isClaimedBox,
                FormFields.create("Points", pointsField),
                daysClaimedBox,
                daysNeededBox
        );

        attachEvents();
    }

    private void attachEvents() {   
        frequencyGroup.selectedToggleProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                String selectedFrequency = ((RadioButton) newVal).getText();
                boolean isWeekly = selectedFrequency.equals("Weekly");
                
                isClaimedBox.setSelected(false);
                isClaimedBox.setVisible(isWeekly);
                isClaimedBox.setManaged(isWeekly);
            }
        });

        isClaimedBox.selectedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == true) {
                daysNeededBox.setVisible(false);
                daysNeededBox.setManaged(false);
            } else {
                daysNeededBox.setVisible(true);
                daysNeededBox.setManaged(true);
            }
        });
    }

    @Override
    public Node getView() {
        return root;
    }

    @Override
    public void save() {
        String title = titleField.getText();
        int points = pointsField.getValue();
        int daysNeeded = daysNeededField.getValue();
        int daysClaimed = daysClaimedField.getValue();
        
        if (rbOneTime.isSelected()) {
            user.addQuest(Quest.oneTimeQuest(title, points, daysNeeded, daysClaimed));
        } else if (rbWeekly.isSelected()) {
            if (isClaimedBox.isSelected()) {
                user.addQuest(Quest.weeklyQuestClaimedDaily(title, points, daysClaimed));
            } else {
                user.addQuest(Quest.weeklyQuestClaimedOnce(title, points, daysNeeded, daysClaimed));
            }
        } else if (rbMonthly.isSelected()) {
            user.addQuest(Quest.monthlyQuest(title, points, daysNeeded, daysClaimed));
        }
    }

    @Override
    public List<String> validateInput() {
        List<String> feedback = new ArrayList<>();

        feedback.addAll(FormFields.validateTitle(titleField.getText()));
        feedback.addAll(FormFields.validateIntInput("Points", pointsField.getValue(), MIN, MAX_POINTS));
        feedback.addAll(FormFields.validateIntInput("Days Claimed", daysClaimedField.getValue(), MIN, MAX_DAYS));
        
        if (!isClaimedBox.isSelected()) {
            feedback.addAll(FormFields.validateIntInput("Days Needed to Complete", daysNeededField.getValue(), MIN, MAX_DAYS));
            feedback.addAll(FormFields.assertGreaterThanOrEqual(
                daysNeededField.getValue(), 
                daysClaimedField.getValue(), 
                "Days Needed to Complete", 
                "Days Claimed"
            ));
        }

        return feedback;
    }
}
