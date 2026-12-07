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
    private final Consumer<PointSource> deleteAction;
    private final Consumer<PointSource> editAction;

    public SourceCard(PointSource source, Consumer<PointSource> deleteAction, Consumer<PointSource> editAction) {
        this.source = source;
        this.deleteAction = deleteAction;
        this.editAction = editAction;
    }

    public Parent getCard() {
        getStyleClass().add("point-card");

        if (source instanceof Streak) {
            StreakCard card = new StreakCard((Streak) source);
            getChildren().add(card.getCard());
        } else if (source instanceof Quest) {
            QuestCard card = new QuestCard((Quest) source);
            getChildren().add(card.getCard());
        } else {
            MonthlyBonusCard card = new MonthlyBonusCard((MonthlyBonus) source);
            getChildren().add(card.getCard());
        }

        // Buttons
        getChildren().add(CardButtons.getButtons(source, deleteAction, editAction));
        return this;
    }


}
