package com.github.st1cko.view.components.forms;

import java.util.List;

import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.model.Quest;
import com.github.st1cko.model.Streak;
import com.github.st1cko.model.User;
import com.github.st1cko.util.ButtonActionEvent;
import com.github.st1cko.util.UiUtils;
import com.github.st1cko.view.components.helpers.FormFields;
import com.github.st1cko.view.components.helpers.Spacer;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

public class EditDialog {
    private final Stage stage = new Stage();
    private final Object model;
    private Form editForm;

    private final ScrollPane root = new ScrollPane();
    private final VBox mainBox = new VBox(12);
    private String type = "";

    private final Button deleteBtn = new Button("Delete");
    private final Button cancelBtn = new Button("Cancel");
    private final Button saveBtn = new Button("Save");
    private final HBox footer = new HBox(10, deleteBtn, Spacer.get(), cancelBtn, saveBtn);
    private final VBox formContainer = new VBox();

    public EditDialog(Window owner, Object model) {
        this.model = model;

        stage.initOwner(owner);
        stage.initModality(Modality.APPLICATION_MODAL);

        buildUI();
        configureForm();
        attachEvents();

        stage.setScene(new Scene(root));
        stage.sizeToScene();
        stage.centerOnScreen();
        stage.setTitle("Edit " + type);
    }

    private void buildUI() {
        // TODO: Apply CSS
        footer.setAlignment(Pos.CENTER_LEFT);

        mainBox.getChildren().addAll(formContainer, new Separator(), footer);
        root.getStyleClass().add("modal-dialog");
        root.setContent(mainBox);

        // User can't have a delete button
        deleteBtn.setVisible(!(model instanceof User));
        deleteBtn.setManaged(!(model instanceof User));
    }

    private void configureForm() {
        if (model instanceof User user) {
            type = "User Information";
            editForm = new UserEditForm(user);
        } else if (model instanceof Streak streak) {
            type = "Streak";
            editForm = new StreakEditForm(streak);
        } else if (model instanceof Quest quest) {
            type = getQuestType(quest);
            editForm = new QuestEditForm(quest);
        } else if (model instanceof MonthlyBonus bonus) {
            type = "Monthly Bonus";
            editForm = new MonthlyBonusEditForm(bonus);
        } else {
            throw new IllegalArgumentException(
                    "Unsupported model: " + model.getClass()
            );
        }

        formContainer.getChildren().setAll(editForm.getView());
    }

    private String getQuestType(Quest quest) {
        return switch (quest.getFrequency()) {
            case ONE_TIME -> "One-Time Quest";
            case MONTHLY -> "Monthly Quest";
            case WEEKLY -> quest.isClaimedDaily()
                ? "Weekly Quest (Claimed Daily)"
                : "Weekly Quest (Resets Every Monday";
        };
    }

    private void attachEvents() {
        saveBtn.setOnAction(e -> {
            List<String> feedback = editForm.validateInput();

            if (!feedback.isEmpty()) {
                FormFields.showInputValidationFeedback(stage, feedback);
                return;
            }

            editForm.save();
            stage.close();
        });

        cancelBtn.setOnAction(e -> close());

        UiUtils.setDebouncedAction(deleteBtn, e -> root.fireEvent(new ButtonActionEvent(ButtonActionEvent.DELETE, model)));
    }

    public void show() {
        stage.showAndWait();
    }

    public void close() {
        stage.close();
    }
}