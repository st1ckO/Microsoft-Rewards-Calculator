package com.github.st1cko.view.components.helpers;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class FormFields {
    public static Node create(String label, TextField field) {
        // TODO: Apply CSS
        return new VBox(5, new Label(label), field);
    }

    public static Node create(String label, TextField field, String tooltipText) {
        // TODO: Apply CSS
        HBox labelContainer = new HBox(new Label(label), HoverableInfo.create(tooltipText));
        return new VBox(5, labelContainer, field);
    }

    public static Node create(String label, Spinner<Integer> field) {
        // TODO: Apply CSS
        field.setEditable(true);
        return new VBox(5, new Label(label), field);
    }

    public static Node create(String label, Spinner<Integer> field, String tooltipText) {
        // TODO: Apply CSS
        field.setEditable(true);
        HBox labelContainer = new HBox(new Label(label), HoverableInfo.create(tooltipText));
        return new VBox(5, labelContainer, field);
    }

    public static Node createPointsSection(List<Integer> points, List<Spinner<Integer>> pointFields, int min, int max, boolean isEdit) {
        // TODO: Apply CSS
        VBox section = new VBox(5);
        section.getChildren().add(new Label("Points Per Day"));

        HBox fields = new HBox(5);

        for (int i = 0; i < 7; i++) {
            Spinner<Integer> field;
            
            if (isEdit) {
                field = new Spinner<>(min, max, points.get(i));
            } else {
                field = new Spinner<>(min, max, min);
            }
            
            field.setEditable(true);
            field.setPrefWidth(65);

            VBox dayField = new VBox(5, new Label("Day" + (i + 1)), field);
            pointFields.add(field);
            fields.getChildren().add(dayField);
        }

        section.getChildren().add(fields);
        return section;
    }

    public static void showInputValidationFeedback(Stage stage, List<String> feedback) {
        // TODO: Apply CSS
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setTitle("Invalid Input");
        alert.setContentText(String.join("\n", feedback));

        alert.initOwner(stage);
        alert.initModality(Modality.WINDOW_MODAL);
        alert.showAndWait();
    }

    public static final UnaryOperator<TextFormatter.Change> INTEGER_FILTER = change -> {
        if (change.getControlNewText().matches("-?\\d*")) {
            return change;
        }

        return null;
    };

    public static void makeIntegerOnlyAndLimitToMax(Spinner<Integer> field) {
        field.getEditor().setTextFormatter(new TextFormatter<>(INTEGER_FILTER));
        
        field.getEditor().focusedProperty().addListener((obs, wasFocused, isFocused) -> {
            if (!isFocused) {
                String text = field.getEditor().getText().trim();

                if (text.isEmpty() || text.equals("-")) {
                    if (field.getValueFactory() != null) {
                        field.getValueFactory().setValue(0);
                    }

                    field.getEditor().setText("0");
                }
            }
        });
    }

    public static List<String> validateTitle(String title) {
        List<String> feedback = new ArrayList<>();
        final int MAX_LENGTH = 30;

        if (title == null || title.strip().length() == 0) {
            feedback.add("• Title cannot be empty.");
        }

        if (title.length() > MAX_LENGTH) {
            feedback.add("• Title must not exceed " + MAX_LENGTH + " characters.");
        }

        return feedback;
    }

    public static List<String> validateIntInput(String inputName, int input, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("min (" + min + ") must not exceed max (" + max + ").");
        }

        List<String> feedback = new ArrayList<>();

        if (input < min || input > max) {
            feedback.add("• " + inputName + " must be between " + min + " (inclusive) and " + max + " (inclusive).");
        }

        return feedback;
    }

    public static List<String> assertGreaterThan(int greater, int lesser, String greaterText, String lesserText) {
        List<String> feedback = new ArrayList<>();

        if (greater <= lesser) {
            feedback.add("• " + greaterText + " must be greater than " + lesserText + ".");
        }

        return feedback;
    }

    public static List<String> assertGreaterThanOrEqual(int greater, int lesser, String greaterText, String lesserText) {
        List<String> feedback = new ArrayList<>();

        if (greater < lesser) {
            feedback.add("• " + greaterText + " must be greater than or equal to " + lesserText + ".");
        }

        return feedback;
    }
}
