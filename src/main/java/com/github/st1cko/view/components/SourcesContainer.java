package com.github.st1cko.view.components;

import java.util.function.Function;

import com.github.st1cko.model.User;
import com.github.st1cko.view.components.cards.SourceCard;

import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;

public class SourcesContainer extends VBox {
    private User user;

    public SourcesContainer(User user) {
        this.user = user;
        init();
    }

    private void init() {
        // Streak
        TilePane streaks = new TilePane();
        bindDataToTilePane(user.getStreaks(), streaks, streak -> new SourceCard(streak));

        Label streakLabel = new Label("Streak");
        streakLabel.getStyleClass().add("title-lg");
        VBox streakContainer = new VBox(streakLabel, streaks);
        streakContainer.getStyleClass().add("panel-surface");

        // Quest
        TilePane quests = new TilePane();
        bindDataToTilePane(user.getQuests(), quests, quest -> new SourceCard(quest));

        Label questLabel = new Label("Quest");
        questLabel.getStyleClass().add("title-lg");
        VBox questContainer = new VBox(questLabel, quests);
        questContainer.getStyleClass().add("panel-surface");

        // Monthly Bonus
        TilePane bonuses = new TilePane();
        bindDataToTilePane(user.getMonthlyBonuses(), bonuses, bonus -> new SourceCard(bonus));

        Label bonusLabel = new Label("Monthly Bonus");
        bonusLabel.getStyleClass().add("title-lg");
        VBox bonusContainer = new VBox(bonusLabel, bonuses);
        bonusContainer.getStyleClass().add("panel-surface");

        getChildren().addAll(streakContainer, questContainer, bonusContainer);
    }

    private <T> void bindDataToTilePane(ObservableList<T> dataList, TilePane pane, Function<T, Node> cardFactory) {
        for (T item : dataList) {
            pane.getChildren().add(cardFactory.apply(item));
        }

        dataList.addListener((ListChangeListener<T>) change -> {
            while (change.next()) {
                if (change.wasRemoved()) {
                    pane.getChildren().remove(change.getFrom(), change.getFrom() + change.getRemovedSize());
                }

                if (change.wasAdded()) {
                    for (int i = change.getFrom(); i < change.getTo(); i++) {
                        pane.getChildren().add(i, cardFactory.apply(dataList.get(i)));
                    }
                }
            }
        });
    }
}
