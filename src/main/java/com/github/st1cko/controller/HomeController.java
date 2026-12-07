package com.github.st1cko.controller;

import com.github.st1cko.model.History;
import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.model.PointSource;
import com.github.st1cko.model.Quest;
import com.github.st1cko.model.Streak;
import com.github.st1cko.model.User;
import com.github.st1cko.view.HomeView;
import com.github.st1cko.view.components.DeleteConfirmation;
import com.github.st1cko.view.event.CardActionEvent;

public class HomeController {
    private final User user;
    private final HomeView view;

    public HomeController(User user, HomeView view) {
        this.user = user;
        this.view = view;
    }

    public void bindCardEvents() {
        view.addEventHandler(CardActionEvent.DELETE, e -> {
            Object source = e.getSource();
            confirmDelete(source);
            e.consume();
        });

        view.addEventHandler(CardActionEvent.EDIT, e -> {
            Object source = e.getSource();
            handleEdit(source);
            e.consume();
        });
    }

    private void handleEdit(Object source) {
        // show edit form
    }

    private void confirmDelete(Object source) {
        boolean deleteConfirmed = false; 
        
        if (source instanceof PointSource pointSource) {
            deleteConfirmed = DeleteConfirmation.show(pointSource.getTitle());
        } else if (source instanceof History history) {
            deleteConfirmed = DeleteConfirmation.show(history.getCreatedAt().toString().replace("T", " "));
        }

        if (deleteConfirmed) {
            handleDelete(source);
        }
    }

    private void handleDelete(Object source) {
        if (source instanceof Streak) {
            user.deleteStreak((Streak) source);
        } else if (source instanceof Quest) {
            user.deleteQuest((Quest) source);
        } else if (source instanceof MonthlyBonus) {
            user.deleteMonthlyBonus((MonthlyBonus) source);
        } else if (source instanceof History) {
            user.deleteHistory((History) source);
        }
    }
}
