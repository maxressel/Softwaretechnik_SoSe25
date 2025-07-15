package de.hsrm.mi.raumplaner.ui.RaumplanerUI;

import java.util.List;

import de.hsrm.mi.raumplaner.commands.CommandManager;
import de.hsrm.mi.raumplaner.commands.CreateCommand;
import de.hsrm.mi.raumplaner.exceptions.ExceptionKeywords;
import de.hsrm.mi.raumplaner.exceptions.MoveException;
import de.hsrm.mi.raumplaner.exceptions.ResizeException;
import de.hsrm.mi.raumplaner.exceptions.RotationException;
import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.PositionableRectangle;
import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissController;
import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissView;
import de.hsrm.mi.raumplaner.ui.MenuBarUI.MenuBarController;
import de.hsrm.mi.raumplaner.ui.MenuBarUI.MenuBarListener;
import de.hsrm.mi.raumplaner.ui.MenuBarUI.MenuBarView;
import de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelMenuController;
import de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelMenuView;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;
import de.hsrm.mi.raumplaner.utils.Utils;
import javafx.scene.control.Alert;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;

public class RaumplanerViewController {
    private Stage stage;

    private RaumplanerView raumplanerView;
    private MenuBarView menuBarView;
    private MoebelMenuView moebelMenuView;
    private GrundrissView grundrissView;

    private MenuBarController menuBarController;
    private MoebelMenuController moebelMenuController;
    private GrundrissController grundrissController;

    private Grundriss grundriss;

    public RaumplanerViewController() {
        grundriss = Grundriss.getInstance();

        menuBarController = new MenuBarController(this);
        moebelMenuController = new MoebelMenuController(this);
        grundrissController = new GrundrissController();

        // MenuBarListener direkt hier setzen
        menuBarController.setMenuBarListener(new MenuBarListener() {
            @Override
            public void onLaengeChangeRequested(Rectangle moebelstueck, int newLaenge)
                    throws MoveException, ResizeException, RotationException {
                int oldLaenge = moebelstueck.getLaenge();
                List<Rectangle> moebelstuecke = grundriss.getChildren().stream()
                        .filter(r -> r instanceof PositionableRectangle)
                        .toList();
                moebelstueck.setLaenge(newLaenge);
                if (!Utils.canPlace(moebelstueck, moebelstuecke, grundriss)) {
                    String msg = !Utils.isInsideGrundriss(moebelstueck, grundriss) ? "Länge muss in Grundriss passen"
                            : "Illegales Stapeln durch Veränderung der Länge wurde verhindert!";
                    moebelstueck.setLaenge(oldLaenge);
                    // Utils.showInfo(grundrissView, msg, 10, 10);
                    Utils.throwException(ExceptionKeywords.RESIZE, msg);
                }
                RaumplanerViewController.this.updateViewsForMoebelstueck(moebelstueck);
            }

            @Override
            public void onBreiteChangeRequested(Rectangle moebelstueck, int newBreite)
                    throws MoveException, ResizeException, RotationException {
                int oldBreite = moebelstueck.getBreite();
                List<Rectangle> moebelstuecke = grundriss.getChildren().stream()
                        .filter(r -> r instanceof PositionableRectangle)
                        .toList();
                moebelstueck.setBreite(newBreite);
                if (!Utils.canPlace(moebelstueck, moebelstuecke, grundriss)) {

                    String msg = !Utils.isInsideGrundriss(moebelstueck, grundriss) ? "Breite muss in Grundriss passen"
                            : "Illegales Stapeln durch Veränderung der Breite wurde verhindert!";
                    moebelstueck.setBreite(oldBreite);
                    // Utils.showInfo(grundrissView, msg, 10, 10);
                    Utils.throwException(ExceptionKeywords.RESIZE, msg);
                }
                RaumplanerViewController.this.updateViewsForMoebelstueck(moebelstueck);
            }

            @Override
            public void onWinkelChangeRequested(Rectangle moebelstueck, double newWinkel)
                    throws MoveException, ResizeException, RotationException {
                double deltaWinkel = newWinkel - moebelstueck.getWinkel();
                rotate(moebelstueck, deltaWinkel);
                RaumplanerViewController.this.updateViewsForMoebelstueck(moebelstueck);
            }

            @Override
            public void onGrundrissLaengeChangeRequested(Grundriss grundriss, int newLaenge) {
                // Prüfen ob Grundriss leer ist
                if (grundriss.getChildren() == null || grundriss.getChildren().isEmpty()) {
                    grundriss.setLaenge(newLaenge);
                    // TextField mit neuem Wert aktualisieren
                    menuBarController.updateGrundrissFields();
                    grundrissController.updateGrundrissSize();
                    raumplanerView.updateGrundrissLaenge(newLaenge);

                    resizeWindowToGrundriss(grundriss.getBreite(), newLaenge);

                    grundrissView.refresh();
                } else {
                    // Fehlermeldung anzeigen
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Änderung nicht möglich");
                    alert.setHeaderText(null);
                    alert.setContentText(
                            "Die Grundriss-Länge kann nur geändert werden, wenn keine Möbelstücke vorhanden sind!");
                    alert.showAndWait();

                    // TextField auf alten Wert zurücksetzen
                    menuBarController.updateGrundrissFields();
                    grundrissController.updateGrundrissSize();
                }
            }

            @Override
            public void onGrundrissBreiteChangeRequested(Grundriss grundriss, int newBreite) {
                // Prüfen ob Grundriss leer ist
                if (grundriss.getChildren() == null || grundriss.getChildren().isEmpty()) {
                    grundriss.setBreite(newBreite);
                    // TextField mit neuem Wert aktualisieren
                    menuBarController.updateGrundrissFields();
                    grundrissController.updateGrundrissSize();
                    raumplanerView.updateGrundrissBreite(newBreite);

                    resizeWindowToGrundriss(newBreite, grundriss.getLaenge());

                    grundrissView.refresh();

                } else {
                    // Fehlermeldung anzeigen
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Änderung nicht möglich");
                    alert.setHeaderText(null);
                    alert.setContentText(
                            "Die Grundriss-Breite kann nur geändert werden, wenn keine Möbelstücke vorhanden sind!");
                    alert.showAndWait();

                    // TextField auf alten Wert zurücksetzen
                    menuBarController.updateGrundrissFields();
                    grundrissController.updateGrundrissSize();
                }
            }

        });

        menuBarController.updateGrundrissFields();

        menuBarController.getMenubarView().getLoeschenButton().setOnAction(e -> {
            deleteMoebelstueck(menuBarController.getCurrentMoebelstueck());
        });

        menuBarView = menuBarController.getMenubarView();
        moebelMenuView = moebelMenuController.getMoebelMenuView();
        grundrissView = grundrissController.getGrundrissView();

        raumplanerView = new RaumplanerView(menuBarView, moebelMenuView, grundrissView);

        // TESTING TESTING
        // Random random = new Random();
        // for (int i = 0; i < 3; i++) {
        // addMoebelstueck(
        // new Moebelstueck("Möbel " + (i + 1), i, random.nextInt(100, 300),
        // random.nextInt(100, 300),
        // null, new Position(0, 0), Paint.valueOf("#7676d1ff")));
        // }
    }

    public void deleteMoebelstueck(Rectangle moebelstueck) {
        // 1. Aus dem Model entfernen
        grundriss.getChildren().remove(moebelstueck);

        // 2. Aus der GrundrissView entfernen (inklusive UI-Cleanup)
        grundrissController.removeMoebelstueck(moebelstueck);

        // 3. MenuBar auf Grundriss-Ansicht zurücksetzen
        menuBarController.changeSelectedView(false, null);
    }

    /**
     * Fügt ein Möbelstück zum Grundriss hinzu.
     * 
     * @param paint        Farbe der View im Grundriss
     * @param moebelstueck Moebelstück, welches dem Grundstück hinzugefügt werden
     *                     soll
     */
    public void addMoebelstueck(Rectangle moebelstueck, Paint paint) {
        grundriss.getChildren().add(moebelstueck);
        RectangleView rectangleView = new RectangleView(moebelstueck);
        rectangleView.getSelectedProperty().addListener((obs, oldVal, newVal) -> {
            menuBarController.changeSelectedView(newVal, moebelstueck);
        });
        grundrissController.addRectangle(rectangleView);
        CommandManager.getInstance().executeCommand(new CreateCommand(rectangleView, this));
    }

    @Deprecated
    /**
     * default color of #ff5555
     * 
     * @deprecated use {@link #addMoebelstueck(Moebelstueck, Paint)} instead
     * @param moebelstueck
     */
    public void addMoebelstueck(Rectangle moebelstueck) {
        addMoebelstueck(moebelstueck, moebelstueck.getPaint());
    }

    /**
     * Aktualisiert alle Views, die das gegebene Möbelstück anzeigen
     */
    private void updateViewsForMoebelstueck(Rectangle moebelstueck) {
        // Alle RectangleViews im GrundrissController durchsuchen und das entsprechende
        // aktualisieren
        if (grundrissController != null) {
            grundrissController.updateRectangleViewForMoebelstueck(moebelstueck);
        }
    }

    public void rotate(Rectangle moebelstueck, double delta) throws MoveException, ResizeException, RotationException {
        double temp = moebelstueck.getWinkel();
        moebelstueck.setWinkel((moebelstueck.getWinkel() + delta) % 360);
        if (moebelstueck.getWinkel() < 0) {
            moebelstueck.setWinkel(moebelstueck.getWinkel() + 360);
        }
        List<Rectangle> moebelstuecke = grundriss.getChildren().stream()
                .filter(r -> r instanceof PositionableRectangle)
                .toList();
        if (!Utils.canPlace(moebelstueck, moebelstuecke, grundriss)) {
            String msg = !Utils.isInsideGrundriss(moebelstueck, grundriss)
                    ? "Möbelstück muss sich auch nach der Rotiation noch innerhalb des Grundriss befinden"
                    : "Illegales Stapeln durch Veränderung der Rotation wurde verhindert!";
            moebelstueck.setWinkel(temp);
            throw new RotationException(msg);
        }
        System.out.println("Winkel von m: " + moebelstueck.getWinkel());
    }

    private void resizeWindowToGrundriss(int neueBreite, int neueLaenge) {
        int zusatzBreite = 300;
        int zusatzHoehe = 120;
        int maxWindowWidth = 1920;
        int maxWindowHeight = 1080;

        if (stage != null) {
            int fensterBreite = neueBreite + zusatzBreite;
            int fensterHoehe = neueLaenge + zusatzHoehe;

            boolean scrollBreite = fensterBreite > maxWindowWidth;
            boolean scrollLaenge = fensterHoehe > maxWindowHeight;

            // Fenstergröße begrenzen
            stage.setWidth(scrollBreite ? maxWindowWidth : fensterBreite);
            stage.setHeight(scrollLaenge ? maxWindowHeight : fensterHoehe);

            // Scrollbarkeit setzen (wenn Breite oder Länge zu groß)
            raumplanerView.setGrundrissScrollable(scrollBreite || scrollLaenge);
        }
    }

    public RaumplanerView getRaumplanerView() {
        return raumplanerView;
    }

    public void setRaumplanerView(RaumplanerView raumplanerView) {
        this.raumplanerView = raumplanerView;
    }

    public MenuBarView getMenuBarView() {
        return menuBarView;
    }

    public void setMenuBarView(MenuBarView menuBarView) {
        this.menuBarView = menuBarView;
    }

    public MoebelMenuView getMoebelMenuView() {
        return moebelMenuView;
    }

    public void setMoebelMenuView(MoebelMenuView moebelMenuView) {
        this.moebelMenuView = moebelMenuView;
    }

    public GrundrissView getGrundrissView() {
        return grundrissView;
    }

    public void setGrundrissView(GrundrissView grundrissView) {
        this.grundrissView = grundrissView;
    }

    public MenuBarController getMenuBarController() {
        return menuBarController;
    }

    public void setMenuBarController(MenuBarController menuBarController) {
        this.menuBarController = menuBarController;
    }

    public MoebelMenuController getMoebelMenuController() {
        return moebelMenuController;
    }

    public void setMoebelMenuController(MoebelMenuController moebelMenuController) {
        this.moebelMenuController = moebelMenuController;
    }

    public GrundrissController getGrundrissController() {
        return grundrissController;
    }

    public void setGrundrissController(GrundrissController grundrissController) {
        this.grundrissController = grundrissController;
    }

    public Grundriss getGrundriss() {
        return grundriss;
    }

    public void setGrundriss(Grundriss grundriss) {
        this.grundriss = grundriss;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

}
