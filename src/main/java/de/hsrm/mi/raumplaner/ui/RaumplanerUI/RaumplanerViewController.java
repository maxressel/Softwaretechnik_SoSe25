package de.hsrm.mi.raumplaner.ui.RaumplanerUI;

import java.util.Random;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissController;
import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissView;
import de.hsrm.mi.raumplaner.ui.MenuBarUI.MenuBarController;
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

        menuBarController = new MenuBarController();
        moebelMenuController = new MoebelMenuController(this);
        grundrissController = new GrundrissController();

        menuBarView = menuBarController.getMenubarView();
        moebelMenuView = moebelMenuController.getMoebelMenuView();
        grundrissView = grundrissController.getGrundrissView();

        raumplanerView = new RaumplanerView(menuBarView, moebelMenuView, grundrissView);

        // TESTING TESTING
        Random random = new Random();
        for (int i = 0; i < 3; i++) {
            addMoebelstueck(
                    new Moebelstueck("Möbel " + (i + 1), 100, random.nextInt(100, 300), random.nextInt(100, 300),
                            null, new Position(0, 0)));
        }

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
        RectangleView rectangleView = new RectangleView(new Rectangle(moebelstueck.getName(),
                moebelstueck.getStackability(), moebelstueck.getBreite(), moebelstueck.getLaenge(), null),
                paint);
        grundrissView.addRectangleView(rectangleView);
        rectangleView.getSelectedProperty().addListener((obs, oldVal, newVal) -> {
            menuBarView.changeSelectedView(newVal, moebelstueck);
        });
        grundrissController.addRectangle(rectangleView);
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
