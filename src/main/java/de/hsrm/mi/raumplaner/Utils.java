package de.hsrm.mi.raumplaner;

import java.util.function.Supplier;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.Rectangle;
import javafx.geometry.Rectangle2D;
import javafx.scene.layout.Pane;

public class Utils {
    private Utils() {
    }

    /**
     * Macht ein Pane draggable. Aktualisiert ggf. die Position im zugehörigen
     * Rectangle.
     *
     * @param node        das JavaFX-Element, das gezogen werden soll
     * @param rectangle   das zugehörige Modell
     * @param isDraggable Supplier, der sagt, ob Drag aktuell erlaubt ist
     */
    public static void makeDraggable(Pane node, Rectangle rectangle, Supplier<Boolean> isDraggable) {
        final double[] dragDelta = new double[2];

        node.setOnMousePressed(e -> {
            if (!isDraggable.get())
                return;
            dragDelta[0] = e.getSceneX() - node.getLayoutX();
            dragDelta[1] = e.getSceneY() - node.getLayoutY();
            node.toFront();
        });

        node.setOnMouseDragged(e -> {
            if (!isDraggable.get())
                return;

            double newX = e.getSceneX() - dragDelta[0];
            double newY = e.getSceneY() - dragDelta[1];

            Pane parent = (Pane) node.getParent();
            if (parent != null) {
                newX = Math.max(0, Math.min(newX, parent.getWidth() - node.getWidth()));
                newY = Math.max(0, Math.min(newY, parent.getHeight() - node.getHeight()));
            }

            node.setLayoutX(newX);
            node.setLayoutY(newY);

            if (rectangle instanceof Moebelstueck) {
                ((Moebelstueck) rectangle).setPosition(new Position((int) newX, (int) newY));
            }
        });
    }

    public static boolean canStack(Moebelstueck bottom, Moebelstueck top) {
        if (!overlaps(top, bottom) || top.getStackability() > bottom.getStackability()) {
            return true;
        }
        return false;
    };

    public static boolean overlaps(Moebelstueck a, Moebelstueck b) {
        Rectangle2D ra = new Rectangle2D(a.getPosition().getX(), a.getPosition().getY(), a.getBreite(), a.getLaenge());
        Rectangle2D rb = new Rectangle2D(b.getPosition().getX(), b.getPosition().getY(), b.getBreite(), b.getLaenge());
        return ra.intersects(rb);
    }
}
