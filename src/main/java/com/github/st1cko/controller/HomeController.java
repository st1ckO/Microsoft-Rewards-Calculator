package com.github.st1cko.controller;

import com.github.st1cko.model.PointSource;
import com.github.st1cko.model.User;
import com.github.st1cko.view.MainView;

public class HomeController {
    private final User user;
    // private final MainView view;

    public HomeController(User user) {
        this.user = user;
    }

    public void showEditForm(PointSource source) {

    }

    public void showDeleteConfirmation(PointSource source) {
        
    }
}
