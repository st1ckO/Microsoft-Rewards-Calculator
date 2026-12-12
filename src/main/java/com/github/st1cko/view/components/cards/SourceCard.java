package com.github.st1cko.view.components.cards;

import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.model.PointSource;
import com.github.st1cko.model.Quest;
import com.github.st1cko.model.Streak;

import javafx.scene.control.Separator;
import javafx.scene.layout.VBox;

public class SourceCard extends VBox {
    private final PointSource source;

    public SourceCard(PointSource source) {
        this.source = source;
        init();
    }

    private void init() {
        getStyleClass().add("point-card");

        VBox card;

        if (source instanceof Streak) {
            card = new StreakCard((Streak) source);
            getChildren().add(card);
        } else if (source instanceof Quest) {
            card = new QuestCard((Quest) source);
            getChildren().add(card);
        } else if (source instanceof MonthlyBonus) {
            card = new MonthlyBonusCard((MonthlyBonus) source);
            getChildren().add(card);
        }

        // Buttons
        getChildren().addAll(new Separator(), new CardButtons(source));

        // Layout
        setSpacing(5);
    }
}
