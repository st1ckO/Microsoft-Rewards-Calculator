package com.github.st1cko.controller;

import java.time.format.DateTimeFormatter;

import com.github.st1cko.model.History;
import com.github.st1cko.model.User;
import com.github.st1cko.util.ButtonActionEvent;
import com.github.st1cko.view.HistoryView;
import com.github.st1cko.view.components.helpers.DeleteConfirmation;

public class HistoryController {
    private final User user;
    private final HistoryView view;

    public HistoryController(User user, HistoryView view) {
        this.user = user;
        this.view = view;
        attachEvents();
    }

    public void attachEvents() {
        view.addEventHandler(ButtonActionEvent.DELETE, e -> {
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
        if (source instanceof History) {
            user.deleteHistory((History) source);
        }
    }
}
