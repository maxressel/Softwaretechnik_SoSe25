package de.hsrm.mi.raumplaner.ui.GrundrissUI;

import java.util.Arrays;
import java.util.List;

import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

public class GrundrissView extends Pane{
    private List<RectangleView> rectangles;

    public GrundrissView() {
        getChildren().add(new Label("Grundriss"));
        rectangles = Arrays.asList(new RectangleView());
        refresh();
    }

    public void refresh() {
        getChildren().addAll(rectangles);
    }
}
