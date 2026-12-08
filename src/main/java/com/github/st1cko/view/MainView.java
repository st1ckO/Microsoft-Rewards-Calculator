package com.github.st1cko.view;

import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class MainView extends TabPane {
    private final HomeView homeView;
    private final HistoryView historyView;
    
    // Child Vie
    
    public MainView(HomeView homeView, HistoryView historyView) {
        this.homeView = homeView;
        this.historyView = historyView;
        init();
    }

    private void init() {
        setTabClosingPolicy(TabClosingPolicy.UNAVAILABLE);

        Tab homeTab = new Tab("Home", homeView);
        Tab historyTab = new Tab("History", historyView);
        getTabs().addAll(homeTab, historyTab);
    }


    
}
