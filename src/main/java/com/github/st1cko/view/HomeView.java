package com.github.st1cko.view;

import com.github.st1cko.model.User;
import com.github.st1cko.view.components.HomeHeader;
import com.github.st1cko.view.components.SourcesContainer;

import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class HomeView extends ScrollPane {
    private final User user;

    public HomeView(User user) {
        this.user = user;
        init();
    }

    private void init() {
        HBox header = new HomeHeader(user);
        StackPane wrapper = new StackPane(header);
        StackPane.setMargin(header, new Insets(20, 20, 0, 20));

        SourcesContainer sources = new SourcesContainer(user);
        VBox container = new VBox(wrapper, sources);
        
        setContent(container);
        setFitToWidth(true);
        setPannable(true);
        setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    }
}
