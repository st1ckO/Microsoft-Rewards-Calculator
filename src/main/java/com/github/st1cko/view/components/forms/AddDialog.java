package com.github.st1cko.view.components.forms;

import java.util.List;

import com.github.st1cko.model.User;
import com.github.st1cko.view.components.helpers.FormFields;
import com.github.st1cko.view.components.helpers.Spacer;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;

public class AddDialog {
    private final Stage stage = new Stage();
    private Form selectedForm;

    private final ScrollPane root = new ScrollPane();
    private final VBox mainBox = new VBox(15);
    
    private final Label headerLabel = new Label("Add Point Source");
    private final Button closeBtn = new Button("X");
    private final HBox header = new HBox(headerLabel, Spacer.get(), closeBtn);

    private final StackPane formContainer = new StackPane();
    private final Label formSelectorLabel = new Label("Point Source Type");
    private final ComboBox<String> formSelector = new ComboBox<>(FXCollections.observableArrayList("Streak", "Quest", "Monthly Bonus"));
    private final StreakAddForm streakForm;
    private final QuestAddForm questForm;
    private final MonthlyBonusAddForm bonusForm;

    private final Button cancelBtn = new Button("Cancel");
    private final Button saveBtn = new Button("Save");
    private final HBox footer = new HBox(10, Spacer.get(), cancelBtn, saveBtn);

    private boolean saved = false;
    
    public AddDialog(Window owner, User user) {
        streakForm = new StreakAddForm(user);
        questForm = new QuestAddForm(user);
        bonusForm = new MonthlyBonusAddForm(user);

        stage.initOwner(owner);
        stage.initModality(Modality.APPLICATION_MODAL);

        buildUI();
        attachEvents();

        Scene modalScene = new Scene(root);
        modalScene.getStylesheets().add(
            AddDialog.class.getResource("/com/github/st1cko/styles/theme.css").toExternalForm()
        );

        stage.initStyle(StageStyle.TRANSPARENT);
        stage.setScene(modalScene);
        stage.sizeToScene();
        stage.centerOnScreen();
    }

    private void buildUI() {
        headerLabel.getStyleClass().add("title-lg");
        headerLabel.setAlignment(Pos.CENTER);
        closeBtn.getStyleClass().add("btn-close");

        formSelectorLabel.getStyleClass().add("label-md");
        formSelector.getSelectionModel().select("Streak");
        formSelector.setMaxWidth(Double.MAX_VALUE);

        selectedForm = streakForm;
        formContainer.getChildren().setAll(selectedForm.getView());
        
        saveBtn.getStyleClass().add("btn-primary");
        footer.setAlignment(Pos.CENTER_LEFT);

        mainBox.getChildren().addAll(
            header, 
            new Separator(), 
            formSelectorLabel, 
            formSelector, 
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

    private void attachEvents() {
        closeBtn.setOnAction(e -> {
            close();
        });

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
