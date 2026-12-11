package com.github.st1cko.util;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ButtonBase;
import javafx.util.Duration;

public final class UiUtils {
    private static final Duration DEFAULT_COOLDOWN = Duration.millis(200);

    private UiUtils() {}

    public static void setDebouncedAction(ButtonBase button, Duration cooldown, EventHandler<ActionEvent> action) {
        button.setOnAction(event -> {
            button.setDisable(true);
            action.handle(event);

            PauseTransition pause = new PauseTransition(cooldown);
            pause.setOnFinished(e -> button.setDisable(false));
            pause.play();
        });
    }

    public static void setDebouncedAction(ButtonBase button, EventHandler<ActionEvent> action) {
        setDebouncedAction(button, DEFAULT_COOLDOWN, action);
    }

    
}
