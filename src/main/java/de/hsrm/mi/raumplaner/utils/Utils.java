package de.hsrm.mi.raumplaner.utils;

import java.util.List;
import java.util.function.Supplier;

import de.hsrm.mi.raumplaner.commands.CommandManager;
import de.hsrm.mi.raumplaner.commands.MoveCommand;
import de.hsrm.mi.raumplaner.exceptions.ExceptionKeywords;
import de.hsrm.mi.raumplaner.exceptions.MoveException;
import de.hsrm.mi.raumplaner.exceptions.ResizeException;
import de.hsrm.mi.raumplaner.exceptions.RotationException;
import de.hsrm.mi.raumplaner.model.Fenster;
import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.PositionableRectangle;
import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.model.Tuer;
import de.hsrm.mi.raumplaner.model.Wand;
import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissView;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;
import javafx.animation.PauseTransition;
import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import javafx.animation.PauseTransition;
import javafx.geometry.Point2D;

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
     * Macht ein {@link RectangleView} draggable.
     * 
     * Während des Ziehens wird die Position des zugehörigen Modells
     * ({@link Rectangle})
     * laufend aktualisiert. Das Ziehen wird so eingeschränkt, dass das Möbelstück
     * (inkl. Rotation)
     * nicht außerhalb des Grundrisses platziert werden kann.
     * 
     * Beim Loslassen wird überprüft, ob die neue Position gültig ist
     * (keine unzulässige Überlappung mit anderen Möbelstücken und innerhalb des
     * Grundrisses).
     * Ist die Platzierung unzulässig, wird das Möbelstück an seine alte Position
     * zurückgesetzt,
     * für kurze Zeit mit einem roten Rand markiert und eine Info-Nachricht
     * angezeigt.
     * 
     * Während des Ziehens wird das {@code RectangleView} im Vordergrund gehalten.
     *
     * @param rectangleView das {@link RectangleView}, das gezogen werden soll
     * @param isDraggable   Supplier, der angibt, ob das Ziehen aktuell erlaubt ist
     */
    public static void makeDraggable(RectangleView rectangleView, Supplier<Boolean> isDraggable) {
        final double[] dragDelta = new double[2];
        final double[] oldPosition = new double[2];
        final int[] originalIndex = { 0 };

        rectangleView.setOnMousePressed(e -> {
            if (!isDraggable.get())
                return;
            rectangleView.setWasDragged(false);
            dragDelta[0] = e.getSceneX() - rectangleView.getLayoutX();
            dragDelta[1] = e.getSceneY() - rectangleView.getLayoutY();

            oldPosition[0] = rectangleView.getLayoutX();
            oldPosition[1] = rectangleView.getLayoutY();
            // rectangleView.toFront();
            Pane parent = (Pane) rectangleView.getParent();
            originalIndex[0] = parent.getChildren().indexOf(rectangleView);
        });

        rectangleView.setOnMouseDragged(e -> {
            if (!isDraggable.get())
                return;

            rectangleView.setWasDragged(true);

            double newX = e.getSceneX() - dragDelta[0];
            double newY = e.getSceneY() - dragDelta[1];

            Pane parent = (Pane) rectangleView.getParent();

            double grundrissBreite = parent.getWidth();
            double grundrissHöhe = parent.getHeight();

            rectangleView.setLayoutX(newX);
            rectangleView.setLayoutY(newY);

            Rectangle r = rectangleView.getRectangle();

            Point2D[] corners = Utils.getCornersAt(r, newX, newY);

            double minX = corners[0].getX();
            double minY = corners[0].getY();
            double maxX = minX;
            double maxY = minY;

            for (int i = 1; i < 4; i++) {
                double x = corners[i].getX();
                double y = corners[i].getY();
                if (x < minX)
                    minX = x;
                if (y < minY)
                    minY = y;
                if (x > maxX)
                    maxX = x;
                if (y > maxY)
                    maxY = y;
            }

            double dx = 0, dy = 0;
            if (minX < 0)
                dx = -minX;
            if (maxX > grundrissBreite)
                dx = grundrissBreite - maxX;
            if (minY < 0)
                dy = -minY;
            if (maxY > grundrissHöhe)
                dy = grundrissHöhe - maxY;

            newX += dx;
            newY += dy;

            rectangleView.setLayoutX(newX);
            rectangleView.setLayoutY(newY);

            if (r instanceof PositionableRectangle pr) {
                pr.setPosition(new Position((int) newX, (int) newY));
            }
        });
        rectangleView.setOnMouseReleased(e -> {
            if (!isDraggable.get())
                return;
            System.out.println("Winkel von m: " + rectangleView.getRectangle().getWinkel());
            Pane parent = (Pane) rectangleView.getParent();
            RectangleView grundrissView = parent.getChildren().stream()
                    .filter(c -> c instanceof RectangleView rv && rv.getRectangle() instanceof Grundriss)
                    .map(c -> (RectangleView) c)
                    .findFirst()
                    .orElseThrow(() -> new IllegalStateException("GrundrissView nicht gefunden"));
            Grundriss grundriss = (Grundriss) grundrissView.getRectangle();

            // dynamisch: alle anderen Möbel auf dem Grundriss
            var alle = parent.getChildren().stream()
                    .filter(c -> c instanceof RectangleView rv && rv.getRectangle() instanceof PositionableRectangle)
                    .map(c -> ((RectangleView) c).getRectangle())
                    .map(r -> (Rectangle) r)
                    .toList();
            Rectangle m = rectangleView.getRectangle();
            if (!Utils.canPlace(m, alle, grundriss)) {
                String msg = !Utils.isInsideGrundriss(m, grundriss) ? "Unzulässige Position!"
                        : "Stapeln wurde verhindert!";
                // zurücksetzen
                rectangleView.setLayoutX(oldPosition[0]);
                rectangleView.setLayoutY(oldPosition[1]);
                ((PositionableRectangle) m).setPosition(new Position((int) oldPosition[0], (int) oldPosition[1]));
                System.out.println("Ungültige Platzierung!");
                // Utils.showWarning("illegale Verschiebung!");
                rectangleView.setStyle("-fx-border-color: red;");
                PauseTransition pause = new PauseTransition(Duration.seconds(1));
                pause.setOnFinished(ev -> rectangleView.setStyle(""));
                pause.play();
                // showInfo(parent, msg, 10, 10);
                parent.getChildren().remove(rectangleView);
                parent.getChildren().add(originalIndex[0], rectangleView);
                try {
                    throwException(ExceptionKeywords.MOVE, msg);
                } catch (MoveException | ResizeException | RotationException e1) {
                    e1.printStackTrace();
                    System.err.println("Fehler: " + e1.getMessage());
                }

            } else {
                ((PositionableRectangle) m)
                        .setPosition(new Position((int) rectangleView.getLayoutX(), (int) rectangleView.getLayoutY()));
                rectangleView.setStyle("");
                CommandManager.getInstance().executeCommand(new MoveCommand(rectangleView, oldPosition[0],
                        oldPosition[1], rectangleView.getLayoutX(), rectangleView.getLayoutY()));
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
        System.out.println(top instanceof Wand);

        System.out.println(bottom instanceof Wand);

        if ((top instanceof Wand) && (bottom instanceof Wand)) {
            return true;
        }
        return top.getStackability() > bottom.getStackability();
    };

    /**
     * Prüft, ob das Möbelstück {@code top} an seiner aktuellen Position
     * gültig platziert werden darf.
     * 
     * Dazu wird überprüft:
     * 
     * -    ob es sich mit anderen Möbelstücken überlappt und dabei die Stapelregeln
     *      eingehalten werden ({@link #canBeStackedOn(Rectangle, Rectangle)})
     * -    ob es vollständig innerhalb des {@link Grundriss} liegt
     * -    falls es eine {@link Tuer} ist: ob es vollständig auf einer {@link Wand}
     *      liegt
     * -    falls es ein {@link Fenster} ist: ob seine lange Seite am äußeren Rand
     *      des {@link Grundriss} anliegt
     *      
     * Wird eine dieser Bedingungen verletzt, gilt die Platzierung als ungültig.
     *
     * @param top       das zu prüfende Möbelstück
     * @param alle      Liste aller Möbelstücke im Grundriss (einschließlich
     *                  {@code top})
     * @param grundriss der Grundriss, in dem platziert wird
     * @return {@code true}, wenn die Platzierung zulässig ist; {@code false} sonst
     */
    public static boolean canPlace(Rectangle top, List<Rectangle> alle, Grundriss grundriss) {
        for (Rectangle bottom : alle) {
            if (bottom == top)
                continue;
            if (overlaps(top, bottom) && !canBeStackedOn(top, bottom)) {
                return false;
            }
        }

        if (!isInsideGrundriss(top, grundriss)) {
            return false;
        }

        if (top instanceof Tuer) {
            boolean vollAufWand = alle.stream()
                    .filter(bottom -> bottom instanceof Wand)
                    .anyMatch(wand -> isFullyInside(top, wand));
            if (!vollAufWand) {
                return false;
            }
        }

        if (top instanceof Fenster) {
            if (!isLongSideAtEdge(top, grundriss)) {
                return false;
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
     * Berechnet die vier Eckpunkte eines {@link Rectangle} an einer beliebigen
     * Position.
     * 
     * Dabei werden Position, Breite, Länge und Rotation des Rechtecks
     * berücksichtigt
     * und die Eckpunkte in Weltkoordinaten zurückgegeben.
     * 
     * @param r    das {@link Rectangle}, dessen Ecken berechnet werden
     * @param posX die linke obere X-Position, an der das Rechteck platziert ist
     * @param posY die linke obere Y-Position, an der das Rechteck platziert ist
     * @return Array mit den vier Eckpunkten im Uhrzeigersinn, beginnend oben links
     */
    public static Point2D[] getCornersAt(Rectangle r, double posX, double posY) {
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
        Point2D[] axes = new Point2D[8];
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
        final double EPSILON = 1.0;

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

            if (worldX < -EPSILON || worldX > grundrissBreite + EPSILON ||
                    worldY < -EPSILON || worldY > grundrissHöhe + EPSILON) {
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

    /**
     * Hilfsfunktion zum anzeigen von Warnungen
     *
     * @param text darzustellender Text
     */
    public static void showWarning(String text) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Ungültige Platzierung");
        alert.setHeaderText(null);
        alert.setContentText(text);
        alert.showAndWait();
    }

    /**
     * Zeigt ein temporäres Infofeld mit einem Text an der gegebenen Position auf
     * dem Parent-Pane an.
     * 
     * Das Infofeld wird nach 2 Sekunden automatisch wieder entfernt.
     *
     * @param parent das {@link Pane}, auf dem das Infofeld angezeigt werden soll
     * @param text   der anzuzeigende Text
     * @param x      X-Koordinate des Infofelds
     * @param y      Y-Koordinate des Infofelds
     */
    public static void showInfo(Pane parent, String text, double x, double y) {
        Label infoLabel = new Label(text);
        infoLabel.setStyle("-fx-background-color: yellow; -fx-padding: 5; -fx-border-color: black;");
        infoLabel.setLayoutX(x);
        infoLabel.setLayoutY(y);

        parent.getChildren().add(infoLabel);

        PauseTransition pauseInfo = new PauseTransition(Duration.seconds(2));
        pauseInfo.setOnFinished(ev -> parent.getChildren().remove(infoLabel));
        pauseInfo.play();
    }

    /**
     * Wirft eine spezialisierte Exception passend zum {@link ExceptionKeywords}.
     *
     * @param keyword Typ der Exception
     * @param message Fehlermeldung
     * @throws Exception die passende Exception
     */
    public static void throwException(ExceptionKeywords keyword, String message)
            throws MoveException, ResizeException, RotationException {
        switch (keyword) {
            case MOVE -> throw new MoveException(message);
            case RESIZE -> throw new ResizeException(message);
            case ROTATE -> throw new RotationException(message);
            default -> throw new RuntimeException(message);
        }
    }

    /**
     * Prüft, ob die längere Seite eines Rechtecks am äußeren Rand des Grundrisses
     * anliegt.
     * 
     * Wenn die längere Seite horizontal ist, darf sie oben oder unten am Rand
     * anliegen.
     * Wenn die längere Seite vertikal ist, darf sie links oder rechts am Rand
     * anliegen.
     * 
     *
     * @param r         das Rechteck
     * @param grundriss der Grundriss
     * @return {@code true}, wenn die längere Seite des Rechtecks am Rand anliegt
     */
    public static boolean isLongSideAtEdge(Rectangle r, Grundriss grundriss) {
        Position pos = ((PositionableRectangle) r).getPosition();
        double x = pos.getX();
        double y = pos.getY();
        double breite = r.getBreite();
        double laenge = r.getLaenge();

        double grundrissBreite = grundriss.getBreite();
        double grundrissHöhe = grundriss.getLaenge();

        boolean longerSideIsHorizontal = breite >= laenge;

        if (longerSideIsHorizontal) {
            boolean oben = y <= 0 && x >= 0 && (x + breite) <= grundrissBreite;
            boolean unten = (y + laenge) >= grundrissHöhe && x >= 0 && (x + breite) <= grundrissBreite;
            return oben || unten;
        } else {
            boolean links = x <= 0 && y >= 0 && (y + laenge) <= grundrissHöhe;
            boolean rechts = (x + breite) >= grundrissBreite && y >= 0 && (y + laenge) <= grundrissHöhe;
            return links || rechts;
        }
    }

    /**
     * Prüft, ob alle Ecken eines Rechtecks vollständig innerhalb eines anderen
     * Rechtecks liegen.
     *
     * @param inner das innere Rechteck (zu prüfendes)
     * @param outer das äußere Rechteck (Referenz)
     * @return {@code true}, wenn das innere vollständig im äußeren enthalten ist
     */
    public static boolean isFullyInside(Rectangle inner, Rectangle outer) {
        Point2D[] innerCorners = getCorners(inner);
        Point2D[] outerCorners = getCorners(outer);
        final double EPSILON = 1;

        for (Point2D corner : innerCorners) {
            if (!pointInPolygon(corner, outerCorners, EPSILON)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Prüft, ob ein Punkt innerhalb eines (ggf. konvexen oder konkaven) Polygons
     * liegt.
     * Toleriert einen kleinen Fehlerbereich (epsilon) für Punkte nahe am Rand.
     *
     * @param point   der zu prüfende Punkt
     * @param polygon Array der Eckpunkte des Polygons
     * @param epsilon Toleranz für Rundungsfehler
     * @return {@code true}, wenn der Punkt im Polygon liegt
     */
    private static boolean pointInPolygon(Point2D point, Point2D[] polygon, double epsilon) {
        boolean inside = false;
        int n = polygon.length;

        for (int i = 0, j = n - 1; i < n; j = i++) {
            double xi = polygon[i].getX(), yi = polygon[i].getY();
            double xj = polygon[j].getX(), yj = polygon[j].getY();

            if (point.distance(polygon[i]) < epsilon || point.distance(polygon[j]) < epsilon) {
                return true;
            }

            boolean intersect = ((yi > point.getY()) != (yj > point.getY())) &&
                    (point.getX() < (xj - xi) * (point.getY() - yi) / (yj - yi + epsilon) + xi);
            if (intersect)
                inside = !inside;
        }

        return inside;
    }
}
