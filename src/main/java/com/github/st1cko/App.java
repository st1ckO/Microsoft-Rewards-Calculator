package com.github.st1cko;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

import com.github.st1cko.controller.HistoryController;
import com.github.st1cko.controller.HomeController;
import com.github.st1cko.controller.MainController;
import com.github.st1cko.model.User;
import com.github.st1cko.service.SimulationService;
import com.github.st1cko.view.HistoryView;
import com.github.st1cko.view.HomeView;
import com.github.st1cko.view.MainView;

/**
 * JavaFX App
 */
public class App extends Application {
    @Override
    public void start(Stage stage) {
        User user = new User();
        SimulationService simulationService = new SimulationService(user);

        // Views
        HomeView homeView = new HomeView(user);
        HistoryView historyView = new HistoryView(user);
        MainView mainView = new MainView(homeView, historyView);

        Scene scene = new Scene(mainView);
        String css = Objects.requireNonNull(getClass().getResource("/com/github/st1cko/styles/theme.css"), "Missing css file").toExternalForm();
        scene.getStylesheets().add(css);

        // Controllers
        HomeController homeController = new HomeController(user, homeView, simulationService);
        HistoryController historyController = new HistoryController(user, historyView);
        MainController mainController = new MainController(mainView);

        stage.setTitle("Bing Rewards Calculator");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}