package com.github.st1cko.view;

import com.github.st1cko.model.User;

import javafx.scene.control.ScrollPane;

public class HistoryView extends ScrollPane {
    private final User user;

    public HistoryView(User user) {
        this.user = user;
        init();
    }

    private void init() {

    }
}
