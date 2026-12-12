package com.github.st1cko.view.components.helpers;

import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class HoverableInfo {
    private HoverableInfo() {}

    public static StackPane create(String tooltipText) {
        return create(tooltipText, 9); // Default radius of 9px (18px diameter)
    }

    public static StackPane create(String tooltipText, double radius) {
        // Create the circle background
        Circle circle = new Circle(radius);
        circle.setFill(Color.web("#e0e0e0"));
        circle.setStroke(Color.web("#9e9e9e"));
        circle.setStrokeWidth(1);

        // Create the question mark
        Text questionMark = new Text("?");
        questionMark.setFont(Font.font("System", FontWeight.BOLD, radius * 1.3));
        questionMark.setFill(Color.web("#424242"));

        // Combine them in a StackPane (auto-centers children)
        StackPane badge = new StackPane(circle, questionMark);
        badge.setCursor(Cursor.HAND);
        
        // Prevent StackPane from stretching inside larger layouts
        badge.setMaxSize(StackPane.USE_PREF_SIZE, StackPane.USE_PREF_SIZE);

        // 4. Configure and attach the Tooltip
        Tooltip tooltip = new Tooltip(tooltipText);
        tooltip.setShowDelay(Duration.millis(80)); // Faster response on hover
        tooltip.setWrapText(true);
        tooltip.setMaxWidth(250); // Prevents super-wide single-line tooltips
        
        Tooltip.install(badge, tooltip);

        return badge;
    }
}
