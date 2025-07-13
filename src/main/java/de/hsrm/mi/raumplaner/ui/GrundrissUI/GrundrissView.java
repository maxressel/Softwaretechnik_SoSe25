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
    private RectangleView selectedRectangle = null; // ausgewähltes Möbelstück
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

        if (rectangleView != grundrissView) {
            rectangleView.setOnMouseClicked(event -> {
                if(!rectangleView.wasDragged()){
                    handleRectangleClick(rectangleView);
                }
            
            });
        }else{
            rectangleView.setOnMouseClicked(event -> {
                if (selectedRectangle != null) {
                    selectedRectangle.setHighlight(false);
                    selectedRectangle = null; // Auswahl aufheben
                }
            });
        }

        refresh();
    }

    private void handleRectangleClick(RectangleView rectangleView) {
        if (rectangleView == selectedRectangle) {
            // Deselektiere das Rechteck, wenn es bereits ausgewählt ist
            selectedRectangle.setHighlight(false);
            selectedRectangle = null;
        } else {
            // Markiere das neue Rechteck
            if (selectedRectangle != null) {
                selectedRectangle.setHighlight(false); // Entferne Markierung vom vorherigen Rechteck
            }
            selectedRectangle = rectangleView;
            selectedRectangle.setHighlight(true); // Markiere das neue Rechteck
        }

    }

    public void refresh() {
        this.getChildren().clear();
        getChildren().addAll(rectangles);
    }
}
