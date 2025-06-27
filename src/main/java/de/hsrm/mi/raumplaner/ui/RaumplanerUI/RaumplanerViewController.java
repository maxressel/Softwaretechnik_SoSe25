package de.hsrm.mi.raumplaner.ui.RaumplanerUI;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissController;
import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissView;
import de.hsrm.mi.raumplaner.ui.MenuBarUI.MenuBarController;
import de.hsrm.mi.raumplaner.ui.MenuBarUI.MenuBarView;
import de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelMenuController;
import de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelMenuView;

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

        menuBarController = new MenuBarController();
        moebelMenuController = new MoebelMenuController();
        grundrissController = new GrundrissController();

        menuBarView = menuBarController.getMenubarView();
        moebelMenuView = moebelMenuController.getMoebelMenuView();
        grundrissView = grundrissController.getGrundrissView();

        raumplanerView = new RaumplanerView(menuBarView, moebelMenuView, grundrissView);

        grundriss = Grundriss.getInstance();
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
