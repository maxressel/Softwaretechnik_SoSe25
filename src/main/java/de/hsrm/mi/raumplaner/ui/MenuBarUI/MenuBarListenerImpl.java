package de.hsrm.mi.raumplaner.ui.MenuBarUI;

import java.util.List;

import de.hsrm.mi.raumplaner.exceptions.ExceptionKeywords;
import de.hsrm.mi.raumplaner.exceptions.MoveException;
import de.hsrm.mi.raumplaner.exceptions.ResizeException;
import de.hsrm.mi.raumplaner.exceptions.RotationException;
import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.PositionableRectangle;
import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissController;
import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissView;
import de.hsrm.mi.raumplaner.ui.RaumplanerUI.RaumplanerView;
import de.hsrm.mi.raumplaner.ui.RaumplanerUI.RaumplanerViewController;
import de.hsrm.mi.raumplaner.utils.Utils;
import javafx.scene.control.Alert;

public class MenuBarListenerImpl implements MenuBarListener {
    private final RaumplanerViewController raumplanerViewController;
    private final MenuBarController menuBarController;
    private final GrundrissController grundrissController;
    private final RaumplanerView raumplanerView;
    private final GrundrissView grundrissView;

    public MenuBarListenerImpl(
            RaumplanerViewController raumplanerViewController,
            MenuBarController menuBarController,
            GrundrissController grundrissController,
            RaumplanerView raumplanerView,
            GrundrissView grundrissView) {
        this.raumplanerViewController = raumplanerViewController;
        this.menuBarController = menuBarController;
        this.grundrissController = grundrissController;
        this.raumplanerView = raumplanerView;
        this.grundrissView = grundrissView;
    }

    @Override
    public void onLaengeChangeRequested(Rectangle moebelstueck, int newLaenge)
            throws MoveException, ResizeException, RotationException {
        Grundriss grundriss = raumplanerViewController.getGrundriss();
        int oldLaenge = moebelstueck.getLaenge();
        List<Rectangle> moebelstuecke = grundriss.getChildren().stream()
                .filter(r -> r instanceof PositionableRectangle)
                .toList();
        moebelstueck.setLaenge(newLaenge);
        if (!Utils.canPlace(moebelstueck, moebelstuecke, grundriss)) {
            String msg = !Utils.isInsideGrundriss(moebelstueck, grundriss) ? "Länge muss in Grundriss passen"
                    : "Illegales Stapeln durch Veränderung der Länge wurde verhindert!";
            moebelstueck.setLaenge(oldLaenge);
            Utils.throwException(ExceptionKeywords.RESIZE, msg);
        }
        raumplanerViewController.updateViewsForMoebelstueck(moebelstueck);
    }

    @Override
    public void onBreiteChangeRequested(Rectangle moebelstueck, int newBreite)
            throws MoveException, ResizeException, RotationException {
        Grundriss grundriss = raumplanerViewController.getGrundriss();
        int oldBreite = moebelstueck.getBreite();
        List<Rectangle> moebelstuecke = grundriss.getChildren().stream()
                .filter(r -> r instanceof PositionableRectangle)
                .toList();
        moebelstueck.setBreite(newBreite);
        if (!Utils.canPlace(moebelstueck, moebelstuecke, grundriss)) {
            String msg = !Utils.isInsideGrundriss(moebelstueck, grundriss) ? "Breite muss in Grundriss passen"
                    : "Illegales Stapeln durch Veränderung der Breite wurde verhindert!";
            moebelstueck.setBreite(oldBreite);
            Utils.throwException(ExceptionKeywords.RESIZE, msg);
        }
        raumplanerViewController.updateViewsForMoebelstueck(moebelstueck);
    }

    @Override
    public void onWinkelChangeRequested(Rectangle moebelstueck, double newWinkel)
            throws MoveException, ResizeException, RotationException {
        double deltaWinkel = newWinkel - moebelstueck.getWinkel();
        raumplanerViewController.rotate(moebelstueck, deltaWinkel);
        raumplanerViewController.updateViewsForMoebelstueck(moebelstueck);
    }

    @Override
    public void onGrundrissLaengeChangeRequested(Grundriss grundriss, int newLaenge) {
        if (grundriss.getChildren() == null || grundriss.getChildren().isEmpty()) {
            grundriss.setLaenge(newLaenge);
            menuBarController.updateGrundrissFields();
            grundrissController.updateGrundrissSize();
            raumplanerView.updateGrundrissLaenge(newLaenge);
            raumplanerViewController.resizeWindowToGrundriss(grundriss.getBreite(), newLaenge);
            grundrissView.refresh();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Änderung nicht möglich");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Die Grundriss-Länge kann nur geändert werden, wenn keine Möbelstücke vorhanden sind!");
            alert.showAndWait();
            menuBarController.updateGrundrissFields();
            grundrissController.updateGrundrissSize();
        }
    }

    @Override
    public void onGrundrissBreiteChangeRequested(Grundriss grundriss, int newBreite) {
        if (grundriss.getChildren() == null || grundriss.getChildren().isEmpty()) {
            grundriss.setBreite(newBreite);
            menuBarController.updateGrundrissFields();
            grundrissController.updateGrundrissSize();
            raumplanerView.updateGrundrissBreite(newBreite);
            raumplanerViewController.resizeWindowToGrundriss(newBreite, grundriss.getLaenge());
            grundrissView.refresh();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Änderung nicht möglich");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Die Grundriss-Breite kann nur geändert werden, wenn keine Möbelstücke vorhanden sind!");
            alert.showAndWait();
            menuBarController.updateGrundrissFields();
            grundrissController.updateGrundrissSize();
        }
    }
}
