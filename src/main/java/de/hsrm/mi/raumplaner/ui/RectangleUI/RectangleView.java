package de.hsrm.mi.raumplaner.ui.RectangleUI;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.Rectangle;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Paint;

public class RectangleView extends Pane {

    private Rectangle rectangle;

    public RectangleView() {
        rectangle = new Rectangle("Test", 100, 100, 100, null);
        setBackground(Background.fill(Paint.valueOf("#ff5555")));
        setPrefWidth(rectangle.getBreite());
        setPrefHeight(rectangle.getLaenge());
        getChildren().add(new Label(rectangle.getName()));
        if(rectangle instanceof Moebelstueck) {
            Position pos = ((Moebelstueck) rectangle).getPosition();
            setLayoutX(pos.getX());
            setLayoutX(pos.getY()); // TODO: no pos set
        }
    }

}