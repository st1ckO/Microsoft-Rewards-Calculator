package com.github.st1cko.view.components.helpers;

import java.util.Optional;

import com.github.st1cko.view.components.icons.WarningIcon;

import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.StageStyle;

public class DeleteConfirmation {
    private DeleteConfirmation() {}
    
    public static boolean show(String itemName) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("Delete " + itemName + "?");
        alert.setContentText("Are you sure you want to permanently delete this item? This action cannot be undone.");

        // Customize button text
        ButtonType deleteBtnType = new ButtonType("Delete", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelBtnType = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        alert.getButtonTypes().setAll(cancelBtnType, deleteBtnType);

        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(
            DeleteConfirmation.class.getResource("/com/github/st1cko/styles/theme.css").toExternalForm()
        );

        Node deleteButton = dialogPane.lookupButton(deleteBtnType);
        deleteButton.getStyleClass().add("btn-destructive");

        StackPane warningBadge = new StackPane(WarningIcon.get());
        warningBadge.getStyleClass().add("alert-icon-badge");
        alert.setGraphic(warningBadge);

        // Set to transparent to show more of the css designm
        alert.initStyle(StageStyle.TRANSPARENT);
        dialogPane.getScene().setFill(Color.TRANSPARENT);

        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == deleteBtnType;
    }
}
