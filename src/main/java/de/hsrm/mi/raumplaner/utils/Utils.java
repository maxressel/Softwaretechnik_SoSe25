package de.hsrm.mi.raumplaner.utils;

import java.util.List;
import java.util.function.Supplier;

import de.hsrm.mi.raumplaner.commands.CommandManager;
import de.hsrm.mi.raumplaner.commands.MoveCommand;
import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.PositionableRectangle;
import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;
import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.Alert;
import javafx.scene.layout.Pane;

public class Utils {
    private Utils() {
    }

    /**
     * Repräsentiert die Projektion eines Polygons auf eine Achse
     * als Intervall (min bis max).
     */
    private static class Projection {
        double min, max;

        Projection(double min, double max) {
            this.min = min;
            this.max = max;
        }

        boolean overlaps(Projection other) {
            return !(this.max < other.min || other.max < this.min);
        }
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
                ((PositionableRectangle) rectangleView.getRectangle())
                        .setPosition(new Position((int) newX, (int) newY));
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
                CommandManager.getInstance().executeCommand(new MoveCommand(rectangleView, oldPosition[0],
                        oldPosition[1], oldPosition[0] + dragDelta[0], oldPosition[1] + dragDelta[1]));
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
     * Prüft, ob sich die beiden Rechtecke {@code a} und {@code b}
     * überlappen. Die Prüfung erfolgt anhand der Bounding-Boxen der
     * Rechtecke.
     *
     * @param a erstes Rechteck
     * @param b zweites Rechteck
     * @return {@code true}, wenn sich die beiden Rechtecke überlappen
     */
    public static boolean overlapsSimple(Rectangle a, Rectangle b) {
        Rectangle2D ra = new Rectangle2D(
                ((PositionableRectangle) a).getPosition().getX(),
                ((PositionableRectangle) a).getPosition().getY(),
                a.getBreite(), a.getLaenge());
        Rectangle2D rb = new Rectangle2D(
                ((PositionableRectangle) b).getPosition().getX(),
                ((PositionableRectangle) b).getPosition().getY(),
                b.getBreite(), b.getLaenge());
        return ra.intersects(rb);
    }

    /**
     * Prüft, ob zwei Rechtecke (inkl. Rotation) kollidieren.
     * <p>
     * Nutzt das Separating Axis Theorem (SAT), um die vier Ecken beider Rechtecke
     * (inklusive ihrer aktuellen Rotation) als Polygone zu behandeln und prüft,
     * ob diese sich überlappen.
     * </p>
     *
     * @param a erstes Rechteck
     * @param b zweites Rechteck
     * @return {@code true}, wenn die Rechtecke kollidieren, sonst {@code false}
     */
    public static boolean overlapsWithRotation(Rectangle a, Rectangle b) {
        Point2D[] aCorners = getCorners(a);
        Point2D[] bCorners = getCorners(b);

        Point2D[] axes = getAxes(aCorners, bCorners);

        for (Point2D axis : axes) {
            Projection projA = project(aCorners, axis);
            Projection projB = project(bCorners, axis);

            if (!projA.overlaps(projB)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Prüft, ob sich die beiden Rechtecke {@code a} und {@code b} überlappen.
     * 
     * Verwendet für unrotierte Rechtecke eine schnelle Bounding-Box-Prüfung
     * und für mindestens ein rotiertes Rechteck eine SAT-basierte
     * Polygon-Prüfung.
     * 
     *
     * @param a erstes Rechteck
     * @param b zweites Rechteck
     * @return {@code true}, wenn sich die beiden Rechtecke überlappen
     */
    public static boolean overlaps(Rectangle a, Rectangle b) {
        if (a.getWinkel() == 0.0 && b.getWinkel() == 0.0) {
            return overlapsSimple(a, b);
        } else {
            return overlapsWithRotation(a, b);
        }
    }

    /**
     * Berechnet die vier Eckpunkte eines Rechtecks in Weltkoordinaten.
     * 
     * Die Eckpunkte werden unter Berücksichtigung von Position, Breite, Länge und
     * Rotation (Winkel) berechnet.
     * 
     *
     * @param r Rechteck
     * @return Array mit den vier Eckpunkten im Uhrzeigersinn, beginnend oben links
     */
    private static Point2D[] getCorners(Rectangle r) {
        double posX = ((PositionableRectangle) r).getPosition().getX();
        double posY = ((PositionableRectangle) r).getPosition().getY();
        double breite = r.getBreite();
        double laenge = r.getLaenge();
        double winkelGrad = r.getWinkel();

        double cx = posX + breite / 2.0;
        double cy = posY + laenge / 2.0;
        double theta = Math.toRadians(winkelGrad);

        Point2D[] local = {
                new Point2D(-breite / 2, -laenge / 2),
                new Point2D(breite / 2, -laenge / 2),
                new Point2D(breite / 2, laenge / 2),
                new Point2D(-breite / 2, laenge / 2)
        };

        Point2D[] world = new Point2D[4];
        for (int i = 0; i < 4; i++) {
            double x = local[i].getX();
            double y = local[i].getY();
            double rotatedX = x * Math.cos(theta) - y * Math.sin(theta);
            double rotatedY = x * Math.sin(theta) + y * Math.cos(theta);
            world[i] = new Point2D(cx + rotatedX, cy + rotatedY);
        }
        return world;
    }

    /**
     * Erzeugt die Normalvektoren (Trennachsen) aller Kanten der beiden Möbelstücke.
     *
     * Diese Achsen werden für das Separating Axis Theorem genutzt, um die
     * Projektionen
     * beider Polygone zu vergleichen.
     * 
     *
     * @param a Eckpunkte des ersten Möbelstücks
     * @param b Eckpunkte des zweiten Möbelstücks
     * @return Array der Normalvektoren aller Kanten von a und b
     */
    private static Point2D[] getAxes(Point2D[] a, Point2D[] b) {
        Point2D[] axes = new Point2D[4];
        int idx = 0;
        for (int i = 0; i < 4; i++) {
            Point2D p1 = (i < 3) ? a[i + 1] : a[0];
            Point2D edge = p1.subtract(a[i]);
            axes[idx++] = new Point2D(-edge.getY(), edge.getX()).normalize();
        }
        for (int i = 0; i < 4; i++) {
            Point2D p1 = (i < 3) ? b[i + 1] : b[0];
            Point2D edge = p1.subtract(b[i]);
            axes[idx++] = new Point2D(-edge.getY(), edge.getX()).normalize();
        }
        return axes;
    }

    /**
     * Projiziert die gegebenen Eckpunkte eines Möbelstücks auf eine Achse.
     * 
     * Bestimmt das minimale und maximale Skalarprodukt der Punkte mit der Achse,
     * um die Projektion als Intervall zu beschreiben.
     * 
     *
     * @param corners die Eckpunkte des Möbelstücks
     * @param axis    die Achse, auf die projiziert werden soll (muss normiert sein)
     * @return Projektion des Polygons als Intervall
     */
    private static Projection project(Point2D[] corners, Point2D axis) {
        double min = corners[0].dotProduct(axis);
        double max = min;
        for (int i = 1; i < corners.length; i++) {
            double proj = corners[i].dotProduct(axis);
            if (proj < min)
                min = proj;
            if (proj > max)
                max = proj;
        }
        return new Projection(min, max);
    }

    /**
     * Prüft, ob das Rechteck (ohne Rotation) vollständig innerhalb des Grundrisses
     * liegt.
     * Hierbei wird nur die aktuelle Position und die skalierten Breite/Länge
     * betrachtet.
     *
     * @param r         Rechteck
     * @param grundriss Grundriss
     * @return {@code true}, wenn das Rechteck vollständig innerhalb liegt
     */
    public static boolean isInsideGrundrissSimple(Rectangle r, Grundriss grundriss) {
        double posX = ((PositionableRectangle) r).getPosition().getX();
        double posY = ((PositionableRectangle) r).getPosition().getY();
        double breite = r.getBreite();
        double laenge = r.getLaenge();

        double grundrissBreite = grundriss.getBreite();
        double grundrissHöhe = grundriss.getLaenge();

        return posX >= 0 &&
                posY >= 0 &&
                (posX + breite) <= grundrissBreite &&
                (posY + laenge) <= grundrissHöhe;
    }

    /**
     * Prüft, ob das Rechteck (inkl. Rotation) vollständig innerhalb des
     * Grundrisses liegt.
     * Berechnet die Ecken des Rechtecks und prüft diese einzeln.
     *
     * @param r         Rechteck
     * @param grundriss Grundriss
     * @return {@code true}, wenn das Rechteck vollständig innerhalb liegt
     */
    public static boolean isInsideGrundrissWithRotation(Rectangle r, Grundriss grundriss) {
        double posX = ((PositionableRectangle) r).getPosition().getX();
        double posY = ((PositionableRectangle) r).getPosition().getY();
        double breite = r.getBreite();
        double laenge = r.getLaenge();
        double winkelGrad = r.getWinkel();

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
     * Prüft, ob das Rechteck innerhalb des Grundrisses liegt (Fassade).
     * 
     * Verwendet für unrotiertes Rechteck die einfache Prüfung, für rotiertes
     * Rechteck die ausführlichere Prüfung der Eckpunkte.
     * 
     *
     * @param r         Rechteck
     * @param grundriss Grundriss
     * @return {@code true}, wenn das Rechteck vollständig innerhalb liegt
     */
    public static boolean isInsideGrundriss(Rectangle r, Grundriss g) {
        if (r.getWinkel() == 0.0) {
            return isInsideGrundrissSimple(r, g);
        } else {
            return isInsideGrundrissWithRotation(r, g);
        }
    }
}
