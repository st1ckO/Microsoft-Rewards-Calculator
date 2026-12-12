package com.github.st1cko.view.components.forms;

import java.util.List;

import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.model.Quest;
import com.github.st1cko.model.Streak;
import com.github.st1cko.model.User;
import com.github.st1cko.view.components.helpers.FormFields;
import com.github.st1cko.view.components.helpers.Spacer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;

public class EditDialog {
    private final Stage stage = new Stage();
    private final Object model;
    private Form editForm;

    private final ScrollPane root = new ScrollPane();
    private final VBox mainBox = new VBox(12);
    private String type = "";

    private final Label headerLabel = new Label();
    private final Button closeBtn = new Button("X");
    private final HBox header = new HBox(headerLabel, Spacer.get(), closeBtn);

    private final Button cancelBtn = new Button("Cancel");
    private final Button saveBtn = new Button("Save");
    private final HBox footer = new HBox(10, Spacer.get(), cancelBtn, saveBtn);
    private final VBox formContainer = new VBox();
    private boolean saved = false;

    public EditDialog(Window owner, Object model) {
        this.model = model;

        stage.initOwner(owner);
        stage.initModality(Modality.APPLICATION_MODAL);

        buildUI();
        configureForm();
        attachEvents();

        Scene modalScene = new Scene(root);
        modalScene.getStylesheets().add(
            EditDialog.class.getResource("/com/github/st1cko/styles/theme.css").toExternalForm()
        );

        stage.initStyle(StageStyle.TRANSPARENT);
        stage.setScene(modalScene);
        stage.sizeToScene();
        stage.centerOnScreen();
    }

    private void buildUI() {
        headerLabel.setText("Edit " + type);
        headerLabel.getStyleClass().add("title-lg");
        headerLabel.setAlignment(Pos.CENTER);
        closeBtn.getStyleClass().add("btn-close");

        footer.setAlignment(Pos.CENTER_LEFT);

        mainBox.getChildren().addAll(
            header, 
            new Separator(), 
            formContainer, 
            new Separator(), 
            footer
        );
        mainBox.setPadding(new Insets(10));

        root.getStyleClass().add("modal-dialog");
        root.setFitToWidth(true);
        root.setFitToHeight(false);
        root.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        root.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        root.setContent(mainBox);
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
                : "Weekly Quest (Resets Every Monday)";
        };
    }

    private void attachEvents() {
        closeBtn.setOnAction(e -> {
            close();
        });

        saveBtn.setOnAction(e -> {
            List<String> feedback = editForm.validateInput();

            if (!feedback.isEmpty()) {
                FormFields.showValidationFeedback(feedback);
                return;
            }

            editForm.save();
            saved = true;
            close();
        });

        cancelBtn.setOnAction(e -> close());
    }

    public boolean show() {
        stage.showAndWait();
        return saved;
    }

    public void close() {
        stage.close();
    }
}