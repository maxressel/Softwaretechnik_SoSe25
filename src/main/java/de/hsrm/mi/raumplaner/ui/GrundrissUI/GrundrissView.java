package de.hsrm.mi.raumplaner.ui.GrundrissUI;

import java.util.ArrayList;
import java.util.List;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Paint;

/**
 * Übergeordnete View, welche alle Möbel sowie den Grundriss beinhaltet
 */
public class GrundrissView extends Pane {

    private List<RectangleView> rectangles;
    RectangleView grundrissView;

    public GrundrissView(Grundriss grundriss) {
        rectangles = new ArrayList<>();
        Label label = new Label("Grundriss"); // oben links label
        label.toFront();
        getChildren().add(label);

        grundrissView = new RectangleView(grundriss, Paint.valueOf("#AAAABB"));
        grundrissView.setDraggable(false); // Grundriss nicht draggable
        addRectangleView(grundrissView);
        refresh();

        // this.widthProperty() // TODO Resizing von grundriss und Möbelstücken
    }

    public void addRectangleView(RectangleView rectangleView) {
        rectangles.add(rectangleView);

        refresh();
    }

    public void refresh() {
        this.getChildren().clear();
        getChildren().addAll(rectangles);
    }

    public RectangleView getGrundrissRectangleView() {
        return grundrissView;
    }    
}
