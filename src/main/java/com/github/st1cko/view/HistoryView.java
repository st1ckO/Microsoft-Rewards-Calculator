package com.github.st1cko.view;

import com.github.st1cko.model.History;
import com.github.st1cko.model.User;
import com.github.st1cko.view.components.HistoryContainer;

import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

public class HistoryView extends ScrollPane {
    private final User user;
    private final VBox mainContainer = new VBox();

    public HistoryView(User user) {
        this.user = user;
        init();
    }

    private void init() {
        setContent(mainContainer);

        setFitToWidth(true);
        setFitToHeight(false);
        setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        mainContainer.setSpacing(15);
        // mainContainer.setFillWidth(true);
        // mainContainer.setMaxWidth(Double.MAX_VALUE);

        bindHistory();
    }

    private void bindHistory() {
        ObservableList<History> historyList = user.getCalculationHistory();

        for (History history : historyList) {
            mainContainer.getChildren().add(new HistoryContainer(history));
        }

        historyList.addListener((ListChangeListener<History>) change -> {
            while (change.next()) {
                if (change.wasRemoved()) {
                    for (History removed : change.getRemoved()) {
                        mainContainer.getChildren().removeIf(
                            node -> node instanceof HistoryContainer container &&
                            container.getHistory() == removed
                        );
                    }
                }

                if (change.wasAdded()) {
                    for (History added : change.getAddedSubList()) {
                        mainContainer.getChildren().add(0, new HistoryContainer(added));
                    }
                }
            }
        });
    }
}
