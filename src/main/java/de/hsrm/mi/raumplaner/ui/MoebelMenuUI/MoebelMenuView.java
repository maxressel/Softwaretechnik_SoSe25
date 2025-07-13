package de.hsrm.mi.raumplaner.ui.MoebelMenuUI;

import de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelSchabloneUI.MoebelSchabloneView;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class MoebelMenuView extends VBox{
    private VBox moebelMenuHeader;
    private Label moebelMenuLabel;

    private Button newMoebelButton;
    private Label newMoebelLabel;
    private VBox newMoebelBox;

    private MoebelSchabloneView tischSchablone;
    private MoebelSchabloneView stuhlSchablone;
    private MoebelSchabloneView bettSchablone;

    private final int TESTSTACKABILITY = 100;

    public MoebelMenuView() {

        moebelMenuHeader = new VBox();
        moebelMenuLabel = new Label("Möbel Menü");
        moebelMenuHeader.getChildren().add(moebelMenuLabel);
        moebelMenuHeader.getStyleClass().add("moebel-menu-header");
        moebelMenuHeader.setAlignment(Pos.CENTER);
        

        GridPane moebelMenuGrid = new GridPane();
        moebelMenuGrid.setHgap(10); 
        moebelMenuGrid.setVgap(10);

        tischSchablone = new MoebelSchabloneView("Tisch", 200, 100, TESTSTACKABILITY);
        stuhlSchablone = new MoebelSchabloneView("Stuhl", 50, 50, TESTSTACKABILITY);
        bettSchablone = new MoebelSchabloneView("Bett", 200, 100, TESTSTACKABILITY);
        
        newMoebelBox = new VBox(5, newMoebelButton = new Button("+"), newMoebelLabel = new Label("Neues\nMöbelstück"));

        VBox.setVgrow(moebelMenuGrid, Priority.ALWAYS);

        //VBoxes zwei spaltig anordnen
        moebelMenuGrid.add(tischSchablone, 0, 0);
        moebelMenuGrid.add(stuhlSchablone, 1, 0);
        moebelMenuGrid.add(bettSchablone, 0, 1);
        moebelMenuGrid.add(newMoebelBox, 1, 1);
        
        this.getChildren().addAll(moebelMenuHeader, moebelMenuGrid);
        this.getStyleClass().add("moebel-menu-view");
        this.setSpacing(20);
    }



    public Button getNewMoebelButton() {
        return newMoebelButton;
    }



    public MoebelSchabloneView getTischSchablone() {
        return tischSchablone;
    }



    public MoebelSchabloneView getStuhlSchablone() {
        return stuhlSchablone;
    }



    public MoebelSchabloneView getBettSchablone() {
        return bettSchablone;
    }
    
}
