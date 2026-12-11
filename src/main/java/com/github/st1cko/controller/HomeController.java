package com.github.st1cko.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.github.st1cko.model.History;
import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.model.PointSource;
import com.github.st1cko.model.Quest;
import com.github.st1cko.model.Streak;
import com.github.st1cko.model.User;
import com.github.st1cko.repository.HistoryRepository;
import com.github.st1cko.repository.UserRepository;
import com.github.st1cko.service.SimulationService;
import com.github.st1cko.util.CustomActionEvent;
import com.github.st1cko.view.HomeView;
import com.github.st1cko.view.MainView;
import com.github.st1cko.view.components.forms.AddDialog;
import com.github.st1cko.view.components.forms.EditDialog;
import com.github.st1cko.view.components.helpers.DeleteConfirmation;
import com.github.st1cko.view.components.helpers.FormFields;

public class HomeController {
    private final User user;
    private final HomeView view;
    private final MainView tabView;
    private final SimulationService simulationService;
    private final UserRepository userRepository;
    private final HistoryRepository historyRepository;

    public HomeController(User user, HomeView view, MainView tabView, SimulationService simulationService, UserRepository userRepository, HistoryRepository historyRepository) {
        this.user = user;
        this.view = view;
        this.tabView = tabView;
        this.simulationService = simulationService;
        this.userRepository = userRepository;
        this.historyRepository = historyRepository;
        attachEvents();
    }

    public void attachEvents() {
        view.addEventHandler(CustomActionEvent.DELETE, e -> {
            Object source = e.getSource();
            confirmDelete(source);
            e.consume();
        });

        view.addEventHandler(CustomActionEvent.EDIT, e -> {
            Object source = e.getSource();
            showEditForm(source);
            e.consume();
        });
        
        view.addEventHandler(CustomActionEvent.ADD, e -> {
            showAddForm();
            e.consume();
        });

        view.addEventHandler(CustomActionEvent.SIMULATE, e -> {
            if (user.isEmpty()) {
                List<String> feedback = new ArrayList<>();
                feedback.add("• No point source found.");
                FormFields.showValidationFeedback(feedback, "Warning");
            } else {
                try {
                    History history = simulationService.simulateToReachTarget();
                    int id = historyRepository.save(history);
                    history.setId(id);
                    user.addHistory(history);

                    tabView.showHistoryTab();
                } catch (SQLException | IOException error) {
                    FormFields.showValidationFeedback(List.of(error.getMessage()), "Simulation Error");
                }
            }
            
            e.consume();
        });

        view.addEventFilter(CustomActionEvent.UPDATE_DB, e -> {
            try {
                userRepository.save();
            } catch (SQLException error) {
                FormFields.showValidationFeedback(
                    List.of(error.getMessage()), "Database Update Error"
                );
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

        view.fireEvent(new CustomActionEvent(CustomActionEvent.UPDATE_DB, null));
    }

    private void showEditForm(Object source) {
        EditDialog dialog = new EditDialog(view.getScene().getWindow(), source);
        if (dialog.show()) {
            view.fireEvent(new CustomActionEvent(CustomActionEvent.UPDATE_DB, null));
        }
    }

    private void showAddForm() {
        AddDialog dialog = new AddDialog(view.getScene().getWindow(), user);
        if (dialog.show()) {
            view.fireEvent(new CustomActionEvent(CustomActionEvent.UPDATE_DB, null));
        }
    }
}
