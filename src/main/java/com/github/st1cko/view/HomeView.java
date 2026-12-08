package com.github.st1cko.view;

import com.github.st1cko.model.User;
import com.github.st1cko.view.components.HomeHeader;
import com.github.st1cko.view.components.SourcesContainer;

import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

public class HomeView extends ScrollPane {
    private final User user;

    public HomeView(User user) {
        this.user = user;
        init();
    }

    private void init() {
        HomeHeader header = new HomeHeader(user);
        SourcesContainer sources = new SourcesContainer(user);
        VBox container = new VBox(header, sources);
        
        setContent(container);
        setFitToWidth(true);
        setPannable(true);
        setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    }
}
