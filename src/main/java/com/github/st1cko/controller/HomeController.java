package com.github.st1cko.controller;

import com.github.st1cko.model.History;
import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.model.PointSource;
import com.github.st1cko.model.Quest;
import com.github.st1cko.model.Streak;
import com.github.st1cko.model.User;
import com.github.st1cko.service.SimulationService;
import com.github.st1cko.util.ButtonActionEvent;
import com.github.st1cko.view.HomeView;
import com.github.st1cko.view.components.forms.AddDialog;
import com.github.st1cko.view.components.forms.EditDialog;
import com.github.st1cko.view.components.helpers.DeleteConfirmation;

public class HomeController {
    private final User user;
    private final HomeView view;
    private final SimulationService simulationService;

    public HomeController(User user, HomeView view, SimulationService simulationService) {
        this.user = user;
        this.view = view;
        this.simulationService = simulationService;
        attachEvents();
    }

    public void attachEvents() {
        view.addEventHandler(ButtonActionEvent.DELETE, e -> {
            Object source = e.getSource();
            confirmDelete(source);
            e.consume();
        });

        view.addEventHandler(ButtonActionEvent.EDIT, e -> {
            Object source = e.getSource();
            showEditForm(source);
            e.consume();
        });
        
        view.addEventHandler(ButtonActionEvent.ADD, e -> {
            showAddForm();
            e.consume();
        });

        view.addEventHandler(ButtonActionEvent.SIMULATE, e -> {
            simulationService.simulateToReachTarget();
            // TODO: switch to history tab
            e.consume();
        });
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

    private void showEditForm(Object source) {
        EditDialog dialog = new EditDialog(view.getScene().getWindow(), source);
        dialog.show();
    }

    private void showAddForm() {
        AddDialog dialog = new AddDialog(view.getScene().getWindow(), user);
        dialog.show();
    }
}
