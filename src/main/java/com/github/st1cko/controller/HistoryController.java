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
            Object source = e.getSource();
            confirmDelete(source);
            e.consume();
        });
    }

    private void confirmDelete(Object source) {
        boolean deleteConfirmed = false; 
        
        if (source instanceof History history) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy (hh:mm a)");
            deleteConfirmed = DeleteConfirmation.show(history.getCreatedAt().format(formatter));
        }

        if (deleteConfirmed) {
            handleDelete(source);
        }
    }

    private void handleDelete(Object source) {
        if (source instanceof History history) {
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
