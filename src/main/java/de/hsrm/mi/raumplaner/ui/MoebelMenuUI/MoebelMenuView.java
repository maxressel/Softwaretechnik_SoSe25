package de.hsrm.mi.raumplaner.ui.MoebelMenuUI;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class MoebelMenuView extends VBox{
    VBox moebelMenuHeader;
    Label moebelMenuLabel;

    Button tischButton;
    Label tischLabel;

    Button stuhlButton;
    Label stuhlLabel;

    Button bettButton;
    Label bettLabel;

    Button newMoebelButton;
    Label newMoebelLabel;
    public MoebelMenuView() {

        moebelMenuHeader = new VBox();
        moebelMenuLabel = new Label("Möbel Menü");
        moebelMenuHeader.getChildren().add(moebelMenuLabel);

        GridPane moebelMenuGrid = new GridPane();
        moebelMenuGrid.setHgap(10); 
        moebelMenuGrid.setVgap(10);

        tischButton = new Button("Tisch");
        tischLabel = new Label("Tisch");
        moebelMenuGrid.add(tischButton, 0, 0);
        moebelMenuGrid.add(tischLabel, 0, 1);

        stuhlButton = new Button("Stuhl");
        stuhlLabel = new Label("Stuhl");
        moebelMenuGrid.add(stuhlButton, 1, 0);
        moebelMenuGrid.add(stuhlLabel, 1, 1);

        bettButton = new Button("Bett");
        bettLabel = new Label("Bett");
        moebelMenuGrid.add(bettButton, 2, 0);
        moebelMenuGrid.add(bettLabel, 2, 1);

        newMoebelButton = new Button("+");
        newMoebelLabel = new Label("Neues Möbelstück");
        moebelMenuGrid.add(newMoebelButton, 3, 0);
        moebelMenuGrid.add(newMoebelLabel, 3, 1);

        this.getChildren().addAll(moebelMenuHeader, moebelMenuGrid);
    }
    
}
