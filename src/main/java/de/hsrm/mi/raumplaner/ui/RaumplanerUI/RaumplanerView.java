package de.hsrm.mi.raumplaner.ui.RaumplanerUI;

import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissView;
import de.hsrm.mi.raumplaner.ui.MenuBarUI.MenuBarView;
import de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelMenuView;
import javafx.geometry.Pos;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;

public class RaumplanerView extends BorderPane {

    private MenuBarView menuBarView;
    private MoebelMenuView moebelMenuView;
    private GrundrissView grundrissView;
    private ScrollPane grundrissScrollPane;
    HBox mainContent;

    public RaumplanerView(MenuBarView menuBarView, MoebelMenuView moebelMenuView, GrundrissView grundrissView) {
        this.menuBarView = menuBarView;
        this.moebelMenuView = moebelMenuView;
        this.grundrissView = grundrissView;

        mainContent = new HBox();
        mainContent.getChildren().addAll(grundrissView, moebelMenuView);

        // Wichtig: MöbelView bekommt fixe Breite
        moebelMenuView.setMinWidth(250);
        moebelMenuView.setMaxWidth(250);

        // grundrissView darf wachsen
        HBox.setHgrow(grundrissView, Priority.ALWAYS);

        this.setTop(menuBarView);
        this.setCenter(mainContent);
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

    public void updateGrundrissBreite(int neueBreite) {
        if (grundrissView != null) {
            grundrissView.setPrefWidth(neueBreite);
            grundrissView.setMinWidth(neueBreite);
            grundrissView.setMaxWidth(neueBreite);

            if (this.getCenter() instanceof HBox hbox) {
                hbox.requestLayout();
            }
        }
    }

    public void updateGrundrissLaenge(int neueLaenge) {
        if (grundrissView != null) {
            grundrissView.setPrefHeight(neueLaenge);
            grundrissView.setMinHeight(neueLaenge);
            grundrissView.setMaxHeight(neueLaenge);
            // Falls die GrundrissView in einer HBox liegt:
            if (this.getCenter() instanceof HBox hbox) {
                hbox.requestLayout();
            }
        }
    }

    public void setGrundrissScrollable(boolean scrollable) {
        if (scrollable) {
            if (grundrissScrollPane == null) {
                grundrissScrollPane = new ScrollPane(grundrissView);
                grundrissScrollPane.setFitToHeight(false); // WICHTIG: false für ScrollBar bei Höhe!
                grundrissScrollPane.setFitToWidth(false); // false für Breite, falls nötig
                grundrissScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
                grundrissScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            }
            mainContent.getChildren().set(0, grundrissScrollPane);
        } else {
            mainContent.getChildren().set(0, grundrissView);
        }
    }
}
