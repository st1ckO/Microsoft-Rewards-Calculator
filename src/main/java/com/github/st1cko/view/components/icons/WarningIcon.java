package com.github.st1cko.view.components.icons;

import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;

public class WarningIcon {
    private WarningIcon() {}
    
    public static SVGPath get() {
        SVGPath warningIcon = new SVGPath();
        warningIcon.setContent("M12 15H12.01M12 12V9M4.98207 19H19.0179C20.5615 19 21.5233 17.3256 20.7455 15.9923L13.7276 3.96153C12.9558 2.63852 11.0442 2.63852 10.2724 3.96153L3.25452 15.9923C2.47675 17.3256 3.43849 19 4.98207 19Z");
        warningIcon.setFill(Color.TRANSPARENT);
        warningIcon.setStroke(Color.web("#93000A"));
        warningIcon.setStrokeWidth(2);
        warningIcon.setStrokeLineCap(StrokeLineCap.ROUND);
        warningIcon.setStrokeLineJoin(StrokeLineJoin.ROUND);

        return warningIcon;
    }
}
