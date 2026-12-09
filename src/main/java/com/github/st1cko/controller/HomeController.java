package com.github.st1cko.controller;

import java.util.ArrayList;
import java.util.List;

import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.model.PointSource;
import com.github.st1cko.model.Quest;
import com.github.st1cko.model.Streak;
import com.github.st1cko.model.User;
import com.github.st1cko.service.SimulationService;
import com.github.st1cko.util.ButtonActionEvent;
import com.github.st1cko.view.HomeView;
import com.github.st1cko.view.MainView;
import com.github.st1cko.view.components.forms.AddDialog;
import com.github.st1cko.view.components.forms.EditDialog;
import com.github.st1cko.view.components.helpers.DeleteConfirmation;
import com.github.st1cko.view.components.helpers.FormFields;

import javafx.stage.Stage;

public class HomeController {
    private final User user;
    private final HomeView view;
    private final MainView tabView;
    private final SimulationService simulationService;

    public HomeController(User user, HomeView view, MainView tabView,SimulationService simulationService) {
        this.user = user;
        this.view = view;
        this.tabView = tabView;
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
            if (user.isEmpty()) {
                List<String> feedback = new ArrayList<>();
                feedback.add("• No point source found.");
                FormFields.showValidationFeedback(feedback, "Warning");
            } else {
                simulationService.simulateToReachTarget();
                tabView.showHistoryTab();
            }
            
            e.consume();
        });
    }

    private void confirmDelete(Object source) {
        boolean deleteConfirmed = false; 
        
        if (source instanceof PointSource pointSource) {
            deleteConfirmed = DeleteConfirmation.show(pointSource.getTitle());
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
