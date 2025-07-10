package de.hsrm.mi.raumplaner.ui.MoebelMenuUI;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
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

    VBox tischBox;
    VBox stuhlBox;
    VBox bettBox;
    VBox newMoebelBox;

    public MoebelMenuView() {

        moebelMenuHeader = new VBox();
        moebelMenuLabel = new Label("Möbel Menü");
        moebelMenuHeader.getChildren().add(moebelMenuLabel);

        GridPane moebelMenuGrid = new GridPane();
        moebelMenuGrid.setHgap(10); 
        moebelMenuGrid.setVgap(10);

        tischBox = new VBox(5, tischButton = new Button("Tisch"), tischLabel = new Label("Tisch \n 200x100"));

        stuhlBox = new VBox(5, stuhlButton = new Button("Stuhl"), stuhlLabel = new Label("Stuhl \n 50x50"));

        bettBox = new VBox(5, bettButton = new Button("Bett"), bettLabel = new Label("Bett \n 200x100"));
        
        newMoebelBox = new VBox(5, newMoebelButton = new Button("+"), newMoebelLabel = new Label("Neues Möbelstück"));

        VBox.setVgrow(moebelMenuGrid, Priority.ALWAYS);

        //VBoxes zwei spaltig anordnen
        moebelMenuGrid.add(tischBox, 0, 0);
        moebelMenuGrid.add(stuhlBox, 1, 0);
        moebelMenuGrid.add(bettBox, 0, 1);
        moebelMenuGrid.add(newMoebelBox, 1, 1);
        

        this.setStyle("-fx-border-color: transparent transparent transparent black; -fx-border-width: 0 0 0 2px; -fx-padding: 10px;");
        this.getChildren().addAll(moebelMenuHeader, moebelMenuGrid);
    }
    
}
