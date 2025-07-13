package de.hsrm.mi.raumplaner.ui.RectangleUI;

import de.hsrm.mi.raumplaner.Utils;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.Rectangle;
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
        Utils.makeDraggable(this, rectangle, () -> this.draggable);

        // // Drag & Drop Funktion
        // final double[] dragDelta = new double[2];
        // setOnMousePressed(e -> {
        // if (!draggable) {
        // return;
        // }
        // dragDelta[0] = e.getSceneX() - getLayoutX();
        // dragDelta[1] = e.getSceneY() - getLayoutY();
        // toFront(); // Bringt das Rechteck nach vorne
        // });
        // setOnMouseDragged(e -> {
        // if (!draggable) {
        // return;
        // }
        // double newX = e.getSceneX() - dragDelta[0];
        // double newY = e.getSceneY() - dragDelta[1];

        // Pane parent = (Pane) getParent();
        // if (parent != null) {
        // // Begrenzung auf Parent-Bereich
        // newX = Math.max(0, Math.min(newX, parent.getWidth() - getWidth()));
        // newY = Math.max(0, Math.min(newY, parent.getHeight() - getHeight()));
        // }
        // setLayoutX(newX);
        // setLayoutY(newY);

        // if (rectangle instanceof Moebelstueck) {
        // ((Moebelstueck) rectangle).setPosition(new Position((int) newX, (int) newY));
        // }
        // });

        // Initial auf Position setzen
        if (rectangle instanceof Moebelstueck) {
            Position pos = ((Moebelstueck) rectangle).getPosition();
            setLayoutX(pos.getX());
            setLayoutY(pos.getY());
        }
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public void setRectangle(Rectangle rectangle) {
        this.rectangle = rectangle;
    }

    public boolean isDraggable() {
        return draggable;
    }

    public void setDraggable(boolean draggable) {
        this.draggable = draggable;
    }
}