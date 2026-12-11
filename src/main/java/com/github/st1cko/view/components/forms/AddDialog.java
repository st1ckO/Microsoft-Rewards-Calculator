package com.github.st1cko.view.components.forms;

import java.util.List;

import com.github.st1cko.model.User;
import com.github.st1cko.view.components.helpers.FormFields;
import com.github.st1cko.view.components.helpers.Spacer;

import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

public class AddDialog {
    private final Stage stage = new Stage();
    private Form selectedForm;

    private final ScrollPane root = new ScrollPane();
    private final VBox mainBox = new VBox(12);

    private final Button cancelBtn = new Button("Cancel");
    private final Button saveBtn = new Button("Save");
    private final HBox footer = new HBox(10, Spacer.get(), cancelBtn, saveBtn);

    private final StackPane formContainer = new StackPane();
    private final Label formSelectorLabel = new Label("Point Source Type");
    private final ComboBox<String> formSelector = new ComboBox<>(FXCollections.observableArrayList("Streak", "Quest", "Monthly Bonus"));
    private final StreakAddForm streakForm;
    private final QuestAddForm questForm;
    private final MonthlyBonusAddForm bonusForm;
    private boolean saved = false;
    
    public AddDialog(Window owner, User user) {
        streakForm = new StreakAddForm(user);
        questForm = new QuestAddForm(user);
        bonusForm = new MonthlyBonusAddForm(user);

        stage.initOwner(owner);
        stage.initModality(Modality.APPLICATION_MODAL);

        buildUI();
        attachEvents();

        stage.setScene(new Scene(root));
        stage.sizeToScene();
        stage.centerOnScreen();
        stage.setTitle("Add Point Source");
    }

    private void buildUI() {
        // TODO: Apply CSS
        formSelector.getSelectionModel().select("Streak");
        selectedForm = streakForm;
        formContainer.getChildren().setAll(selectedForm.getView());
        
        footer.setAlignment(Pos.CENTER_LEFT);
        mainBox.getChildren().addAll(formSelectorLabel, formSelector, formContainer, new Separator(), footer);
        root.getStyleClass().add("modal-dialog");
        root.setContent(mainBox);
    }

    private void attachEvents() {
        formSelector.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == null) return;

            selectedForm = switch (newVal) {
                case "Streak" -> streakForm;
                case "Quest" -> questForm;
                case "Monthly Bonus" -> bonusForm;
                default -> null;
            };

            formContainer.getChildren().setAll(selectedForm.getView());
        });

        saveBtn.setOnAction(e -> {
            List<String> feedback = selectedForm.validateInput();
            
            if (!feedback.isEmpty()) {
                FormFields.showValidationFeedback(feedback);
                return;
            }

            selectedForm.save();
            saved = true;
            stage.close();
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
