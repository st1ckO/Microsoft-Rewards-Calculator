package com.github.st1cko;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

import com.github.st1cko.controller.HistoryController;
import com.github.st1cko.controller.HomeController;
import com.github.st1cko.model.User;
import com.github.st1cko.repository.Database;
import com.github.st1cko.repository.HistoryRepository;
import com.github.st1cko.repository.UserRepository;
import com.github.st1cko.service.SimulationService;
import com.github.st1cko.view.HistoryView;
import com.github.st1cko.view.HomeView;
import com.github.st1cko.view.MainView;
import com.github.st1cko.view.components.helpers.FormFields;

/**
 * JavaFX App
 */
public class App extends Application {
    @Override
    public void start(Stage stage) {
        User user = new User();
        UserRepository userRepository;
        HistoryRepository historyRepository;

        try {
            Database.initialize();
            userRepository = new UserRepository(user);
            historyRepository = new HistoryRepository(user);
        } catch (SQLException | IOException e) {
            FormFields.showValidationFeedback(List.of(e.getMessage()), "Loading Database Error");
            Platform.exit();
            return;
        }

        SimulationService simulationService = new SimulationService(user);

        // Views
        HomeView homeView = new HomeView(user);
        HistoryView historyView = new HistoryView(user);
        MainView mainView = new MainView(homeView, historyView);

        Scene scene = new Scene(mainView, 1420, 720);
        String css = Objects.requireNonNull(getClass().getResource("/com/github/st1cko/styles/theme.css"), "Missing css file").toExternalForm();
        scene.getStylesheets().add(css);

        // Controllers
        HomeController homeController = new HomeController(user, homeView, mainView, simulationService, userRepository, historyRepository);
        HistoryController historyController = new HistoryController(user, historyView, historyRepository);

        // Layout
        Image icon = new Image(getClass().getResourceAsStream("/com/github/st1cko/app-icon.png"));
        stage.getIcons().add(icon);
        stage.setMinWidth(1430);
        stage.setMinHeight(600);

        stage.setTitle("Microsoft Rewards Calculator");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}