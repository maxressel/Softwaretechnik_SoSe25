package de.hsrm.mi.raumplaner.ui.RectangleUI;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.Rectangle;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.control.Label;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.InnerShadow;
import javafx.scene.layout.Background;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;

public class RectangleView extends Pane {

    private Rectangle rectangle;
    private boolean draggable = true;
    private boolean wasDragged = false; // Erkennen von Dragging, damit Objekte nicht nach dem Draggen markiert werden
    private BooleanProperty selected = new SimpleBooleanProperty(false);;

    public RectangleView(Rectangle rectangle, Paint paint) {
        this.rectangle = rectangle;
        setBackground(Background.fill(paint));
        setPrefWidth(rectangle.getBreite());
        setPrefHeight(rectangle.getLaenge());
        styleProperty().set("box-");
        setEffect(new InnerShadow(BlurType.THREE_PASS_BOX, Color.GRAY, 2, 0, 0, 0));

        // StackPane Wrapper fürs Zentrieren
        Label nameLabel = new Label(rectangle.getName());
        StackPane stack = new StackPane(nameLabel);
        stack.setPrefSize(rectangle.getBreite(), rectangle.getLaenge());
        getChildren().add(stack);

        // Drag & Drop Funktion
        final double[] dragDelta = new double[2];
        setOnMousePressed(e -> {
            if (!draggable) {
                return;
            }
            wasDragged = false;
            dragDelta[0] = e.getSceneX() - getLayoutX();
            dragDelta[1] = e.getSceneY() - getLayoutY();
            toFront(); // Bringt das Rechteck nach vorne
        });
        setOnMouseDragged(e -> {
            if (!draggable) {
                return;
            }
            wasDragged = true;
            double newX = e.getSceneX() - dragDelta[0];
            double newY = e.getSceneY() - dragDelta[1];

            Pane parent = (Pane) getParent();
            if (parent != null) {
                // Begrenzung auf Parent-Bereich
                newX = Math.max(0, Math.min(newX, parent.getWidth() - getWidth()));
                newY = Math.max(0, Math.min(newY, parent.getHeight() - getHeight()));
            }
            setLayoutX(newX);
            setLayoutY(newY);

            if (rectangle instanceof Moebelstueck) {
                ((Moebelstueck) rectangle).setPosition(new Position((int) newX, (int) newY));
            }
        });

        // Initial auf Position setzen
        if (rectangle instanceof Moebelstueck) {
            Position pos = ((Moebelstueck) rectangle).getPosition();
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

    public Rectangle getRectangle() {
        return rectangle;
    }

    public void setRectangle(Rectangle rectangle) {
        this.rectangle = rectangle;
    }

    public boolean wasDragged() {
        return wasDragged;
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
            if (rectangle instanceof Moebelstueck) {
                Position pos = ((Moebelstueck) rectangle).getPosition();
                setLayoutX(pos.getX());
                setLayoutY(pos.getY());
            }
        }
    }

}