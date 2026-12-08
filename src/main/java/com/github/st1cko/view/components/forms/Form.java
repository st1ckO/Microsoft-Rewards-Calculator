package com.github.st1cko.view.components.forms;

import java.util.List;

import javafx.scene.Node;

public interface Form {
    Node getView();
    void save();
    List<String> validateInput();
}
