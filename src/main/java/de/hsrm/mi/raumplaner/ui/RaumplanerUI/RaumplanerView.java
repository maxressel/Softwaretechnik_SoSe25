package de.hsrm.mi.raumplaner.ui.RaumplanerUI;

import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissView;
import de.hsrm.mi.raumplaner.ui.MenuBarUI.MenuBarView;
import de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelMenuView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class RaumplanerView extends BorderPane{

    private MenuBarView menuBarView;
    private MoebelMenuView moebelMenuView;
    private GrundrissView grundrissView;

    private VBox leftSide;
    
    public RaumplanerView(MenuBarView menuBarView, MoebelMenuView moebelMenuView, GrundrissView grundrissView) {
        this.menuBarView = menuBarView;
        this.moebelMenuView = moebelMenuView;
        this.grundrissView = grundrissView;

        leftSide = new VBox();
        leftSide.getChildren().addAll(menuBarView, grundrissView);

        this.setTop(leftSide);
        this.setRight(moebelMenuView);
        this.setCenter(grundrissView);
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

    
}
