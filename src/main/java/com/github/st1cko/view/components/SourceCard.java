package com.github.st1cko.view.components;

import java.util.function.Consumer;

import com.github.st1cko.model.MonthlyBonus;
import com.github.st1cko.model.PointSource;
import com.github.st1cko.model.Quest;
import com.github.st1cko.model.Streak;

import javafx.scene.Parent;
import javafx.scene.layout.VBox;

public class SourceCard extends VBox {
    private final PointSource source;

    public SourceCard(PointSource source) {
        this.source = source;
    }

    public Parent getCard() {
        getStyleClass().add("point-card");

        if (source instanceof Streak) {
            StreakCard card = new StreakCard((Streak) source);
            getChildren().add(card.getCard());
        } else if (source instanceof Quest) {
            QuestCard card = new QuestCard((Quest) source);
            getChildren().add(card.getCard());
        } else if (source instanceof MonthlyBonus) {
            MonthlyBonusCard card = new MonthlyBonusCard((MonthlyBonus) source);
            getChildren().add(card.getCard());
        }

        // Buttons
        getChildren().add(CardButtons.getButtons(source));
        return this;
    }


}
