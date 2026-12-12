package com.github.st1cko.view;

import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class MainView extends TabPane {
    private final Tab homeTab;
    private final Tab historyTab;
    
    // Child Views
    
    public MainView(HomeView homeView, HistoryView historyView) {
        homeTab = new Tab("Home", homeView);
        historyTab = new Tab("History", historyView);

        init();
    }

    private void init() {
        setTabClosingPolicy(TabClosingPolicy.UNAVAILABLE);
        getTabs().addAll(homeTab, historyTab);
    }

    public void showHistoryTab() {
        getSelectionModel().select(historyTab);
    }
}
