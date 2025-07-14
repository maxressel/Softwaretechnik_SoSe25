package de.hsrm.mi.raumplaner.ui.GrundrissUI;

import java.util.ArrayList;
import java.util.List;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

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

        initGrundriss(grundriss);
        refresh();
    }

    private void initGrundriss(Grundriss grundriss) {
        grundrissView = new RectangleView(grundriss);
        grundrissView.setDraggable(false); // Grundriss nicht draggable
        addRectangleView(grundrissView);
    }

    public void addRectangleView(RectangleView rectangleView) {
        rectangles.add(rectangleView);
        refresh();
    }

    /**
     * Synchronisiert die RectangleViews mit den im Grundriss liegenden Werten
     */
    public void syncRectanglesViews(Grundriss grundriss) {
        rectangles.clear();
        initGrundriss(grundriss);
        grundriss.getChildren().forEach(e -> {
            rectangles.add(new RectangleView(e));
        });
        refresh();
    }

    public void refresh() {
        this.getChildren().clear();
        getChildren().addAll(rectangles);
    }

    public void refreshGrundriss() {
        grundrissView.updateFromModel();
    }

    public RectangleView getGrundrissRectangleView() {
        return grundrissView;
    }

    public List<RectangleView> getRectangles() {
        return rectangles;
    }

}
