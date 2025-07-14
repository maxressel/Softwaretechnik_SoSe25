package de.hsrm.mi.raumplaner.ui.RaumplanerUI;

import java.util.Random;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissController;
import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissView;
import de.hsrm.mi.raumplaner.ui.MenuBarUI.MenuBarController;
import de.hsrm.mi.raumplaner.ui.MenuBarUI.MenuBarListener;
import de.hsrm.mi.raumplaner.ui.MenuBarUI.MenuBarView;
import de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelMenuController;
import de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelMenuView;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;
import javafx.scene.paint.Paint;

public class RaumplanerViewController {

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
            public void onLaengeChangeRequested(Moebelstueck moebelstueck, int newLaenge) {
                moebelstueck.setLaenge(newLaenge);
                RaumplanerViewController.this.updateViewsForMoebelstueck(moebelstueck);
            }

            @Override
            public void onBreiteChangeRequested(Moebelstueck moebelstueck, int newBreite) {
                moebelstueck.setBreite(newBreite);
                RaumplanerViewController.this.updateViewsForMoebelstueck(moebelstueck);
            }

            @Override
            public void onWinkelChangeRequested(Moebelstueck moebelstueck, double newWinkel) {
                double deltaWinkel = newWinkel - moebelstueck.getWinkel();
                rotate(moebelstueck, deltaWinkel);
                RaumplanerViewController.this.updateViewsForMoebelstueck(moebelstueck);
            }

        });

        menuBarController.getMenubarView().getLoeschenButton().setOnAction(e -> {
            deleteMoebelstueck(menuBarController.getCurrentMoebelstueck());
        });

        menuBarView = menuBarController.getMenubarView();
        moebelMenuView = moebelMenuController.getMoebelMenuView();
        grundrissView = grundrissController.getGrundrissView();

        raumplanerView = new RaumplanerView(menuBarView, moebelMenuView, grundrissView);

        // TESTING TESTING
        Random random = new Random();
        for (int i = 0; i < 3; i++) {
            addMoebelstueck(
                    new Moebelstueck("Möbel " + (i + 1), i, random.nextInt(100, 300), random.nextInt(100, 300),
                            null, new Position(0, 0), Paint.valueOf("#7676d1ff")));
        }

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
    public void addMoebelstueck(Moebelstueck moebelstueck, Paint paint) {
        grundriss.getChildren().add(moebelstueck);
        RectangleView rectangleView = new RectangleView(moebelstueck);
        rectangleView.getSelectedProperty().addListener((obs, oldVal, newVal) -> {
            menuBarController.changeSelectedView(newVal, moebelstueck);
        });
        grundrissController.addRectangle(rectangleView, moebelstueck);
    }

    @Deprecated
    /**
     * default color of #ff5555
     * 
     * @deprecated use {@link #addMoebelstueck(Moebelstueck, Paint)} instead
     * @param moebelstueck
     */
    public void addMoebelstueck(Moebelstueck moebelstueck) {
        addMoebelstueck(moebelstueck, Paint.valueOf("#ff5555"));
    }

    /**
     * Aktualisiert alle Views, die das gegebene Möbelstück anzeigen
     */
    private void updateViewsForMoebelstueck(Moebelstueck moebelstueck) {
        // Alle RectangleViews im GrundrissController durchsuchen und das entsprechende
        // aktualisieren
        if (grundrissController != null) {
            grundrissController.updateRectangleViewForMoebelstueck(moebelstueck);
        }
    }

    public void rotate(Moebelstueck moebelstueck, double delta) {
        moebelstueck.setWinkel((moebelstueck.getWinkel() + delta) % 360);
        if (moebelstueck.getWinkel() < 0) {
            moebelstueck.setWinkel(moebelstueck.getWinkel() + 360);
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

}
