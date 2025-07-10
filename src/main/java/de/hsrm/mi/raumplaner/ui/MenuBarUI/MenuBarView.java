package de.hsrm.mi.raumplaner.ui.MenuBarUI;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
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
    private GridPane objectGrid;
    private Label objektLabel;
    private Label objLaengeLabel;
    private TextField objLaengeField;
    private Label objCmLabel1;
    private Label winkelLabel;
    private TextField winkelField;
    private Label gradLabel;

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
        undoRedo.setSpacing(10);
        importExport.getChildren().addAll(importButton, exportButton);
        importExport.setSpacing(10);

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

        objectGrid = new GridPane();
        objectGrid.setHgap(10);
        objectGrid.setVgap(5);


        grundrissRow.getChildren().addAll(
                grundrissLabel,
                laengeLabel, laengeField, cmLabel1,
                breiteLabel, breiteField, cmLabel2
        );

        objektLabel = new Label("Stuhl:");
        objLaengeLabel = new Label("Länge:");
        objLaengeField = new TextField();
        objCmLabel1 = new Label("cm");
        winkelLabel = new Label("Winkel:");
        winkelField = new TextField();
        gradLabel = new Label("°");

        winkelField.setPrefWidth(80);
        laengeField.setPrefWidth(80);
        breiteField.setPrefWidth(80);

        // Erste Zeile
        objectGrid.add(objektLabel, 0, 0);
        objectGrid.add(objLaengeLabel, 1, 0);
        objectGrid.add(objLaengeField, 2, 0);
        objectGrid.add(objCmLabel1, 3, 0);
        objectGrid.add(winkelLabel, 4, 0);
        objectGrid.add(winkelField, 5, 0);
        objectGrid.add(gradLabel, 6, 0);

        objBreiteLabel = new Label("Breite:");
        objBreiteField = new TextField();
        objCmLabel2 = new Label("cm");

        objLaengeField.setPrefWidth(80);
        objBreiteField.setPrefWidth(80);

        // Zweite Zeile
        objectGrid.add(objBreiteLabel, 1, 1);
        objectGrid.add(objBreiteField, 2, 1);
        objectGrid.add(objCmLabel2, 3, 1);

        objectSelected = new VBox();
        objectSelected.getChildren().addAll(objectGrid);

        this.getChildren().addAll(leftSide, objectSelected);
        this.setSpacing(10);
        this.getStyleClass().add("menu-bar-view");
    }
}
