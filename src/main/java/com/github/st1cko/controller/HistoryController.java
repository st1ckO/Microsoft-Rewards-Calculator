package com.github.st1cko.controller;

import com.github.st1cko.model.User;
import com.github.st1cko.view.HistoryView;

public class HistoryController {
    private final User user;
    private final HistoryView view;

    public HistoryController(User user, HistoryView view) {
        this.user = user;
        this.view = view;
    }
}
