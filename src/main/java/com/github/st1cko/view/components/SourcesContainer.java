package com.github.st1cko.view.components;

import java.util.function.Function;

import com.github.st1cko.model.User;
import com.github.st1cko.view.components.cards.SourceCard;

import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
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
        streaks.setHgap(10);
        streaks.setVgap(10);
        streaks.setAlignment(Pos.CENTER_LEFT);

        Label streakLabel = new Label("Streak");
        streakLabel.getStyleClass().add("title-lg");
        VBox streakContainer = new VBox(streakLabel, new Separator(), streaks);
        streakContainer.getStyleClass().add("panel-surface");
        streakContainer.setSpacing(10);

        // Quest
        TilePane quests = new TilePane();
        bindDataToTilePane(user.getQuests(), quests, quest -> new SourceCard(quest));
        quests.setHgap(10);
        quests.setVgap(10);
        quests.setAlignment(Pos.CENTER_LEFT);

        Label questLabel = new Label("Quest");
        questLabel.getStyleClass().add("title-lg");
        VBox questContainer = new VBox(questLabel, new Separator(), quests);
        questContainer.getStyleClass().add("panel-surface");
        questContainer.setSpacing(10);

        // Monthly Bonus
        TilePane bonuses = new TilePane();
        bindDataToTilePane(user.getMonthlyBonuses(), bonuses, bonus -> new SourceCard(bonus));
        bonuses.setHgap(10);
        bonuses.setVgap(10);
        bonuses.setAlignment(Pos.CENTER_LEFT);

        Label bonusLabel = new Label("Monthly Bonus");
        bonusLabel.getStyleClass().add("title-lg");
        VBox bonusContainer = new VBox(bonusLabel, new Separator(), bonuses);
        bonusContainer.getStyleClass().add("panel-surface");
        bonusContainer.setSpacing(10);

        getChildren().addAll(streakContainer, questContainer, bonusContainer);

        // Layout
        setPadding(new Insets(20));
        setSpacing(20);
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
