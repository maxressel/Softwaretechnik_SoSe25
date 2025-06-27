package de.hsrm.mi.raumplaner.ui.MenuBarUI;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MenuBarView extends HBox{
    
    private HBox leftSide;
    private VBox importExport;
    private VBox undoRedo;

    private Button exportButton;
    private Button importButton;
    private Button undoButton;
    private Button redoButton;

    private HBox rightSideGrundriss;
    private HBox rightSideSelectedObject;

    private VBox lanegeBreiteGrundriss;
    private VBox laengeBreiteSelectedObject;

    private HBox laengeGrundrissHBox;
    private HBox breiteGrundrissHBox;

    private HBox laengeSelectedObjectHBox;
    private HBox breiteSelectedObjectHBox;
    private HBox winkelSelectedObjectHBox;

    private TextField laengeText;
    private TextField laengeWertText;
    private TextField breiteText;
    private TextField breiteWertText;
    private TextField grundriss;
    private TextField cm;
    private TextField winkelText;
    private TextField moebelName;

    private Label breiteLabel;
    private Label laengeLabel;
    private Label winkelLabel;

    public MenuBarView() {
        //linke Seite
        undoRedo = new VBox();
        importExport = new VBox();

        leftSide = new HBox();

        undoRedo.getChildren().addAll(undoButton, redoButton);
        importExport.getChildren().addAll(importButton, exportButton);

        leftSide.getChildren().addAll(undoRedo, importExport);

        //rechte Seite -> wird austauschbar
        rightSideGrundriss = new HBox();
        rightSideSelectedObject = new HBox();

        lanegeBreiteGrundriss = new VBox();
        laengeBreiteSelectedObject = new VBox();

        laengeGrundrissHBox = new HBox();
        breiteGrundrissHBox = new HBox();
        laengeSelectedObjectHBox = new HBox();
        breiteSelectedObjectHBox = new HBox();

        exportButton = new Button("export");
        importButton = new Button("import");
        undoButton = new Button("undo");
        redoButton = new Button("redo");

        grundriss = new TextField("Grundriss: ");
        laengeText = new TextField("Länge: ");
        breiteText = new TextField("Breite: ");
        winkelText = new TextField("Winkel: ");
        cm = new TextField("cm");
        laengeWertText = new TextField("500");
        breiteWertText = new TextField("800");
        moebelName = new TextField("MoebelName: ");

        laengeLabel = new Label();
        breiteLabel = new Label();
        winkelLabel = new Label();

        laengeGrundrissHBox.getChildren().addAll(laengeText, laengeWertText);
        breiteGrundrissHBox.getChildren().addAll(breiteText, breiteWertText);

        laengeSelectedObjectHBox.getChildren().addAll(laengeText, laengeLabel);
        breiteSelectedObjectHBox.getChildren().addAll(breiteText, breiteLabel);
        winkelSelectedObjectHBox.getChildren().addAll(winkelText, winkelLabel);

        lanegeBreiteGrundriss.getChildren().addAll(laengeGrundrissHBox, breiteGrundrissHBox);
        laengeBreiteSelectedObject.getChildren().addAll(laengeSelectedObjectHBox, breiteSelectedObjectHBox);

        rightSideGrundriss.getChildren().addAll(grundriss, laengeBreiteSelectedObject);
        rightSideSelectedObject.getChildren().addAll(moebelName, laengeBreiteSelectedObject, winkelSelectedObjectHBox);

        this.getChildren().addAll(leftSide, rightSideGrundriss);
    }

    

}
