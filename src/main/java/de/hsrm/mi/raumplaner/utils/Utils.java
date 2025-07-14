package de.hsrm.mi.raumplaner.utils;

import java.util.List;
import java.util.function.Supplier;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.PositionableRectangle;
import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.Alert;
import javafx.scene.layout.Pane;
import javafx.geometry.Point2D;

public class Utils {
    private Utils() {
    }

    /**
     * Macht ein {@link RectangleView} draggable. Während des Ziehens wird die
     * Position
     * des zugehörigen Modells ({@link Moebelstueck}) laufend aktualisiert.
     * 
     * Beim Loslassen wird überprüft, ob die neue Position gültig ist
     * (d. h. keine unzulässige Überlappung mit anderen Möbelstücken gemäß den
     * Stapelregeln). Ist die Platzierung unzulässig, wird das Möbelstück an seine
     * alte Position zurückgesetzt und eine Warnmeldung angezeigt.
     *
     * Während des Ziehens wird das {@code RectangleView} im Vordergrund gehalten
     * und innerhalb der Grenzen seines Parent-Panes bewegt.
     *
     * @param rectangleView das {@link RectangleView}, das gezogen werden soll
     * @param isDraggable   Supplier, der angibt, ob das Ziehen aktuell erlaubt ist
     */
    public static void makeDraggable(RectangleView rectangleView, Supplier<Boolean> isDraggable) {
        final double[] dragDelta = new double[2];
        final double[] oldPosition = new double[2];

        rectangleView.setOnMousePressed(e -> {
            if (!isDraggable.get())
                return;
            rectangleView.setWasDragged(false);
            dragDelta[0] = e.getSceneX() - rectangleView.getLayoutX();
            dragDelta[1] = e.getSceneY() - rectangleView.getLayoutY();

            // hier alte Position merken
            oldPosition[0] = rectangleView.getLayoutX();
            oldPosition[1] = rectangleView.getLayoutY();
            rectangleView.toFront();
        });

        rectangleView.setOnMouseDragged(e -> {
            if (!isDraggable.get())
                return;
            rectangleView.setWasDragged(true);
            double newX = e.getSceneX() - dragDelta[0];
            double newY = e.getSceneY() - dragDelta[1];

            Pane parent = (Pane) rectangleView.getParent();
            if (parent != null) {
                newX = Math.max(0, Math.min(newX, parent.getWidth() - rectangleView.getWidth()));
                newY = Math.max(0, Math.min(newY, parent.getHeight() - rectangleView.getHeight()));
            }

            rectangleView.setLayoutX(newX);
            rectangleView.setLayoutY(newY);

            if (rectangleView.getRectangle() instanceof PositionableRectangle) {
                ((PositionableRectangle) rectangleView.getRectangle()).setPosition(new Position((int) newX, (int) newY));
            }
        });
        rectangleView.setOnMouseReleased(e -> {
            if (!isDraggable.get())
                return;

            Pane parent = (Pane) rectangleView.getParent();

            // dynamisch: alle anderen Möbel auf dem Grundriss
            var alle = parent.getChildren().stream()
                    .filter(c -> c instanceof RectangleView rv && rv.getRectangle() instanceof PositionableRectangle)
                    .map(c -> ((RectangleView) c).getRectangle())
                    .map(r -> (Rectangle) r)
                    .toList();
            Rectangle m = rectangleView.getRectangle();
            if (!Utils.canPlace(m, alle)) {
                // zurücksetzen
                rectangleView.setLayoutX(oldPosition[0]);
                rectangleView.setLayoutY(oldPosition[1]);
                ((PositionableRectangle) m).setPosition(new Position((int) oldPosition[0], (int) oldPosition[1]));
                System.out.println("Ungültige Platzierung!");
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Ungültige Platzierung");
                alert.setHeaderText(null);
                alert.setContentText("Dieses Möbelstück kann hier nicht platziert werden!");
                alert.show();
                rectangleView.setStyle("-fx-border-color: red;");
            } else {
                ((PositionableRectangle) m)
                        .setPosition(new Position((int) rectangleView.getLayoutX(), (int) rectangleView.getLayoutY()));
                rectangleView.setStyle("");
            }

        });

    }

    /**
     * Prüft, ob das Möbelstück {@code top} auf dem Möbelstück {@code bottom}
     * gestapelt
     * werden darf. Dazu muss {@code top} einen höheren Stackability-Wert haben
     * als {@code bottom}.
     *
     * @param top    das obere Möbelstück
     * @param bottom das untere Möbelstück
     * @return {@code true}, wenn {@code top} auf {@code bottom} gestapelt werden
     *         darf
     */
    public static boolean canBeStackedOn(Rectangle top, Rectangle bottom) {
        return top.getStackability() > bottom.getStackability();
    };

    /**
     * Prüft, ob das Möbelstück {@code top} an seiner aktuellen Position
     * platziert werden darf. Dazu wird überprüft, ob es sich mit anderen
     * Möbelstücken überlappt und die Stapel-Regeln eingehalten werden.
     *
     * @param top  das zu prüfende Möbelstück
     * @param alle Liste aller Möbelstücke im Grundriss
     * @return {@code true}, wenn die Platzierung erlaubt ist
     */
    public static boolean canPlace(Rectangle top, List<Rectangle> alle) {
        for (Rectangle bottom : alle) {
            if (bottom == top)
                continue; // sich selbst überspringen
            if (overlaps(top, bottom) && !canBeStackedOn(top, bottom)) {
                return false; // Kollision mit einem unzulässigen Möbelstück
            }
        }
        return true; // keine Probleme gefunden
    }

    /**
     * Prüft, ob sich die beiden Möbelstücke {@code a} und {@code b}
     * überlappen. Die Prüfung erfolgt anhand der Bounding-Boxen der
     * Möbelstücke.
     *
     * @param a erstes Möbelstück
     * @param b zweites Möbelstück
     * @return {@code true}, wenn sich die beiden Möbelstücke überlappen
     */
    public static boolean overlaps(Rectangle a, Rectangle b) {
        Rectangle2D ra = new Rectangle2D(((PositionableRectangle) a).getPosition().getX(),
                ((PositionableRectangle) a).getPosition().getY(), a.getBreite(), a.getLaenge());
        Rectangle2D rb = new Rectangle2D(((PositionableRectangle) b).getPosition().getX(),
                ((PositionableRectangle) b).getPosition().getY(), b.getBreite(), b.getLaenge());
        return ra.intersects(rb);
    }

    /**
     * Prüft, ob das Möbelstück (ohne Rotation) vollständig innerhalb des
     * Grundrisses liegt.
     * Hierbei wird nur die aktuelle Position und die skalierten Breite/Länge
     * betrachtet.
     *
     * @param m         Möbelstück
     * @param grundriss Grundriss
     * @return {@code true}, wenn das Möbelstück vollständig innerhalb liegt
     */
    public static boolean isInsideGrundrissSimple(Moebelstueck m, Grundriss grundriss) {
        double posX = m.getPosition().getX();
        double posY = m.getPosition().getY();
        double breite = m.getBreite();
        double laenge = m.getLaenge();

        double grundrissBreite = grundriss.getBreite();
        double grundrissHöhe = grundriss.getLaenge();

        return posX >= 0 &&
                posY >= 0 &&
                (posX + breite) <= grundrissBreite &&
                (posY + laenge) <= grundrissHöhe;
    }

    /**
     * Prüft, ob das Möbelstück (inkl. Rotation) vollständig innerhalb des
     * Grundrisses liegt.
     * Berechnet die Ecken des Möbelstücks und prüft diese einzeln.
     *
     * @param m         Möbelstück
     * @param grundriss Grundriss
     * @return {@code true}, wenn das Möbelstück vollständig innerhalb liegt
     */
    public static boolean isInsideGrundrissWithRotation(Moebelstueck m, Grundriss grundriss) {
        double posX = m.getPosition().getX();
        double posY = m.getPosition().getY();
        double breite = m.getBreite();
        double laenge = m.getLaenge();
        double winkelGrad = m.getWinkel();

        double grundrissBreite = grundriss.getBreite();
        double grundrissHöhe = grundriss.getLaenge();

        double centerX = posX + breite / 2.0;
        double centerY = posY + laenge / 2.0;

        double theta = Math.toRadians(winkelGrad);

        Point2D[] corners = {
                new Point2D(-breite / 2.0, -laenge / 2.0),
                new Point2D(breite / 2.0, -laenge / 2.0),
                new Point2D(breite / 2.0, laenge / 2.0),
                new Point2D(-breite / 2.0, laenge / 2.0)
        };

        for (Point2D corner : corners) {
            double rotatedX = corner.getX() * Math.cos(theta) - corner.getY() * Math.sin(theta);
            double rotatedY = corner.getX() * Math.sin(theta) + corner.getY() * Math.cos(theta);

            double worldX = centerX + rotatedX;
            double worldY = centerY + rotatedY;

            if (worldX < 0 || worldX > grundrissBreite || worldY < 0 || worldY > grundrissHöhe) {
                return false;
            }
        }

        return true;
    }

      /**
     * Prüft, ob das Möbelstück innerhalb des Grundriss liegt
     * -> Fassade Methode
     *
     * @param m         Möbelstück
     * @param grundriss Grundriss
     * @return {@code true}, wenn das Möbelstück vollständig innerhalb liegt
     */
    public static boolean isInsideGrundriss(Moebelstueck m, Grundriss g) {
    return m.getWinkel() == 0.0
        ? isInsideGrundrissSimple(m, g)
        : isInsideGrundrissWithRotation(m, g);
}
}
