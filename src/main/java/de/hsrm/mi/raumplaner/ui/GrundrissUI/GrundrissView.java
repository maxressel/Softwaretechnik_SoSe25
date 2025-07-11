package de.hsrm.mi.raumplaner.ui.GrundrissUI;

import java.util.ArrayList;
import java.util.List;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Paint;

public class GrundrissView extends Pane {

    private List<RectangleView> rectangles;

    public GrundrissView(Grundriss grundriss) {
        getChildren().add(new Label("Grundriss"));
        rectangles = new ArrayList<>();
        // rectangles = Arrays.asList(
        // new RectangleView(new Rectangle("Rectangle", 100, 100, 50, null),
        // Paint.valueOf("#ff5555")),
        // new RectangleView(new Rectangle("Rectangle 🐄", 50, 50, 50, null),
        // Paint.valueOf("#55ff55")));

        RectangleView grundrissView = new RectangleView(grundriss, Paint.valueOf("#222222"));
        grundrissView.setDraggable(false); // Grundriss nicht draggable
        addRectangleView(grundrissView);
        refresh();
    }

    public void addRectangleView(RectangleView rectangleView) {
        rectangles.add(rectangleView);
        refresh();
    }

    public void refresh() {
        getChildren().removeIf(e -> true); // todo
        getChildren().addAll(rectangles);
    }
}
