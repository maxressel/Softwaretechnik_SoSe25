package de.hsrm.mi.raumplaner.ui.MenuBarUI;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MenuBarView extends HBox{
    
    private final HBox leftSide;
    private final VBox importExport;
    private final VBox undoRedo;

    private final Button exportButton;
    private final Button importButton;
    private final Button undoButton;
    private final Button redoButton;

    //Grundriss
    private HBox grundrissRow;
    private Label grundrissLabel;
    private Label laengeLabel;
    private TextField laengeField;
    private Label cmLabel1;
    private Label breiteLabel;
    private TextField breiteField;
    private Label cmLabel2;

    //Objekt
    private HBox objektRow1;
    private Label objektLabel;
    private Label objLaengeLabel;
    private TextField objLaengeField;
    private Label objCmLabel1;
    private Label winkelLabel;
    private TextField winkelField;
    private Label gradLabel;

    private HBox objektRow2;
    private Label objBreiteLabel;
    private TextField objBreiteField;
    private Label objCmLabel2;

    private VBox objectSelected;


    public MenuBarView() {
        //linke Seite
        undoRedo = new VBox();
        importExport = new VBox();

        leftSide = new HBox();

        exportButton = new Button("export");
        importButton = new Button("import");
        undoButton = new Button("undo");
        redoButton = new Button("redo");

        undoRedo.getChildren().addAll(undoButton, redoButton);
        importExport.getChildren().addAll(importButton, exportButton);

        leftSide.getChildren().addAll(undoRedo, importExport);
        leftSide.setSpacing(10);
        leftSide.getStyleClass().add("menu-bar-left-side");

        grundrissRow = new HBox(10);
        grundrissLabel = new Label("Grundriss:");
        laengeLabel = new Label("Länge:");
        laengeField = new TextField();
        cmLabel1 = new Label("cm");
        breiteLabel = new Label("Breite:");
        breiteField = new TextField();
        cmLabel2 = new Label("cm");

        grundrissRow.getChildren().addAll(
                grundrissLabel,
                laengeLabel, laengeField, cmLabel1,
                breiteLabel, breiteField, cmLabel2
        );

        objektRow1 = new HBox(10);
        objektLabel = new Label("Stuhl:");
        objLaengeLabel = new Label("Länge:");
        objLaengeField = new TextField();
        objCmLabel1 = new Label("cm");
        winkelLabel = new Label("Winkel:");
        winkelField = new TextField();
        gradLabel = new Label("°");

        objektRow1.getChildren().addAll(
                objektLabel,
                objLaengeLabel, objLaengeField, objCmLabel1,
                winkelLabel, winkelField, gradLabel
        );

        objektRow2 = new HBox(10);
        objBreiteLabel = new Label("Breite:");
        objBreiteField = new TextField();
        objCmLabel2 = new Label("cm");

        objektRow2.getChildren().addAll(
                new Label(" "),
                objBreiteLabel, objBreiteField, objCmLabel2
        );

        objectSelected = new VBox();
        objectSelected.getChildren().addAll(objektRow1, objektRow2);

        this.getChildren().addAll(leftSide, objectSelected);
        this.getStyleClass().add("menu-bar-view");
    }
}
