package com.github.st1cko.view.components.cards;

import com.github.st1cko.model.PointSource;
import com.github.st1cko.util.CustomActionEvent;
import com.github.st1cko.util.UiUtils;
import com.github.st1cko.view.components.helpers.Spacer;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.shape.SVGPath;

public class CardButtons extends HBox {
    private PointSource source;

    public CardButtons(PointSource source) {
        this.source = source;
        init();
    }

    private void init() {
        // Delete button
        SVGPath trashIcon = new SVGPath();
        trashIcon.setContent("M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12z M19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z");
        trashIcon.getStyleClass().add("delete-icon");

        Button deleteBtn = new Button();
        deleteBtn.setGraphic(trashIcon);
        deleteBtn.getStyleClass().add("btn-card-delete");

        // Edit button
        SVGPath editIcon = new SVGPath();
        editIcon.setContent("M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25z M20.71 7.04a1.003 1.003 0 0 0 0-1.42l-2.34-2.34 a1.003 1.003 0 0 0-1.42 0l-1.83 1.83 3.75 3.75 1.84-1.82z");
        editIcon.getStyleClass().add("edit-icon");
        editIcon.setScaleX(0.7);
        editIcon.setScaleY(0.7);
        
        Button editBtn = new Button("Edit");
        editBtn.setGraphic(editIcon);
        editBtn.setGraphicTextGap(4);
        editBtn.getStyleClass().add("btn-card-action");
        
        UiUtils.setDebouncedAction(deleteBtn, e -> fireEvent(new CustomActionEvent(CustomActionEvent.DELETE, source, deleteBtn)));
        UiUtils.setDebouncedAction(editBtn, e -> fireEvent(new CustomActionEvent(CustomActionEvent.EDIT, source, editBtn)));

        getChildren().addAll(Spacer.get(), deleteBtn, editBtn);
        setSpacing(5);
    }
}
