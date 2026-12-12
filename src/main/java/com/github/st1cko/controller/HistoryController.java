package com.github.st1cko.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.github.st1cko.model.History;
import com.github.st1cko.model.User;
import com.github.st1cko.repository.HistoryRepository;
import com.github.st1cko.util.CustomActionEvent;
import com.github.st1cko.view.HistoryView;
import com.github.st1cko.view.components.helpers.DeleteConfirmation;
import com.github.st1cko.view.components.helpers.FormFields;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class HistoryController {
    private final User user;
    private final HistoryView view;
    private final HistoryRepository historyRepository;

    public HistoryController(User user, HistoryView view, HistoryRepository historyRepository) {
        this.user = user;
        this.view = view;
        this.historyRepository = historyRepository;

        attachEvents();
    }

    public void attachEvents() {
        view.addEventHandler(CustomActionEvent.DELETE, e -> {
            confirmDelete(e.getData());
            e.consume();
        });
    }

    private void confirmDelete(Object data) {
        boolean deleteConfirmed = false; 
        
        if (data instanceof History history) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy (hh:mm a)");
            double previousScrollPosition = view.getVvalue();

            deleteConfirmed = DeleteConfirmation.show(history.getCreatedAt().format(formatter));

            Platform.runLater(() -> {
                view.setVvalue(previousScrollPosition);
            });
        }

        if (deleteConfirmed) {
            handleDelete(data);
        }
    }

    private void handleDelete(Object data) {
        if (data instanceof History history) {
            try {
                if (historyRepository.delete(history.getId())) {
                    user.deleteHistory(history);
                } else {
                    FormFields.showValidationFeedback(List.of("History not found in database."), "Database Update Error");
                }
                
            } catch (SQLException | IOException e) {
                FormFields.showValidationFeedback(List.of(e.getMessage()), "Database Update Error");
            }
        }
    }
}
