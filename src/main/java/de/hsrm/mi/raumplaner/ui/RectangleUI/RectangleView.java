package de.hsrm.mi.raumplaner.ui.RectangleUI;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.PositionableRectangle;
import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.utils.Utils;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.control.Label;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.InnerShadow;
import javafx.scene.layout.Background;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

public class RectangleView extends Pane {

    private Rectangle rectangle;
    private boolean draggable = true;
    private boolean wasDragged = false; // Erkennen von Dragging, damit Objekte nicht nach dem Draggen markiert werden
    private BooleanProperty selected = new SimpleBooleanProperty(false);;

    public RectangleView(Rectangle rectangle) {
        this.rectangle = rectangle;
        setBackground(Background.fill(rectangle.getPaint()));
        setPrefWidth(rectangle.getBreite());
        setPrefHeight(rectangle.getLaenge());
        styleProperty().set("box-");
        setEffect(new InnerShadow(BlurType.THREE_PASS_BOX, Color.GRAY, 2, 0, 0, 0));

        // StackPane Wrapper fürs Zentrieren
        Label nameLabel = new Label(rectangle.getName());
        StackPane stack = new StackPane(nameLabel);
        stack.setPrefSize(rectangle.getBreite(), rectangle.getLaenge());
        getChildren().add(stack);
        if (rectangle instanceof PositionableRectangle) {
            Utils.makeDraggable(this, () -> this.draggable);
        }

        // Initial auf Position setzen
        if (rectangle instanceof Moebelstueck) {
            Position pos = ((PositionableRectangle) rectangle).getPosition();
            setLayoutX(pos.getX());
            setLayoutY(pos.getY());
        }
    }

    // Umrandung von markiertem Objekt
    public void setHighlight(boolean highlight) {
        if (highlight) {
            setStyle("-fx-border-color: blue; -fx-border-width: 2;");
        } else {
            setStyle("-fx-border-color: transparent; -fx-border-width: 0;");
        }
    }

    /**
     * Aktualisiert die View basierend auf den aktuellen Model-Werten
     */
    public void updateFromModel() {
        if (rectangle != null) {
            // Größe aktualisieren
            setPrefWidth(rectangle.getBreite());
            setPrefHeight(rectangle.getLaenge());

            // StackPane für Label ebenfalls aktualisieren
            if (!getChildren().isEmpty() && getChildren().get(0) instanceof StackPane) {
                StackPane stackPane = (StackPane) getChildren().get(0);
                stackPane.setPrefSize(rectangle.getBreite(), rectangle.getLaenge());
            }

            // Rotation anwenden (falls Winkel geändert wurde)
            setRotate(rectangle.getWinkel());

            // Position aktualisieren (falls es ein Möbelstück ist)
            if (rectangle instanceof PositionableRectangle) {
                Position pos = ((PositionableRectangle) rectangle).getPosition();
                setLayoutX(pos.getX());
                setLayoutY(pos.getY());
            }
        }
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public void setRectangle(Rectangle rectangle) {
        this.rectangle = rectangle;
    }

    public boolean wasDragged() {
        return wasDragged;
    }

    public void setWasDragged(boolean wasDragged) {
        this.wasDragged = wasDragged;
    }

    public boolean isDraggable() {
        return draggable;
    }

    public void setDraggable(boolean draggable) {
        this.draggable = draggable;
    }

    public boolean isSelected() {
        return selected.getValue();
    }

    public BooleanProperty getSelectedProperty() {
        return selected;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((rectangle == null) ? 0 : rectangle.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        RectangleView other = (RectangleView) obj;
        if (rectangle == null) {
            if (other.rectangle != null)
                return false;
        } else if (!rectangle.equals(other.rectangle))
            return false;
        return true;
    }
}