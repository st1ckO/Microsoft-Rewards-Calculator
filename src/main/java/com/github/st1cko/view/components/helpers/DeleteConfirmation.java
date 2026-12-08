package com.github.st1cko.view.components.helpers;

import java.util.Optional;

import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;
import javafx.stage.StageStyle;

public class DeleteConfirmation {
    public static boolean show(String itemName) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Deletion");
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

        // Get warning icon
        SVGPath warningIcon = new SVGPath();
        warningIcon.setContent("M12 15H12.01M12 12V9M4.98207 19H19.0179C20.5615 19 21.5233 17.3256 20.7455 15.9923L13.7276 3.96153C12.9558 2.63852 11.0442 2.63852 10.2724 3.96153L3.25452 15.9923C2.47675 17.3256 3.43849 19 4.98207 19Z");
        warningIcon.setFill(Color.TRANSPARENT);
        warningIcon.setStroke(Color.web("#93000A"));
        warningIcon.setStrokeWidth(2);
        warningIcon.setStrokeLineCap(StrokeLineCap.ROUND);
        warningIcon.setStrokeLineJoin(StrokeLineJoin.ROUND);

        StackPane warningBadge = new StackPane(warningIcon);
        warningBadge.getStyleClass().add("alert-icon-badge");
        alert.setGraphic(warningBadge);

        // Set to transparent to show more of the css designm
        alert.initStyle(StageStyle.TRANSPARENT);
        dialogPane.getScene().setFill(Color.TRANSPARENT);

        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == deleteBtnType;
    }
}
