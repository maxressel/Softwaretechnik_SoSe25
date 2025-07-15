package de.hsrm.mi.raumplaner.ui.MenuBarUI;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MenuBarView extends HBox {

    private final GridPane leftSide;
    private final VBox importExport;
    private final VBox undoRedo;

    private final Button exportButton;
    private final Button importButton;
    private final Button undoButton;
    private final Button redoButton;

    // Grundriss
    private HBox grundrissRow;
    private Label grundrissLabel;
    private Label laengeLabel;
    private TextField laengeField;
    private Label cmLabel1;
    private Label breiteLabel;
    private TextField breiteField;
    private Label cmLabel2;

    // Objekt
    private GridPane objectGrid;
    private Label objektNameLabel;
    private Label objLaengeLabel;
    private TextField objLaengeField;
    private Label objCmLabel1;
    private Label winkelLabel;
    private TextField objWinkelField;
    private Label gradLabel;
    private Button loeschenButton;

    private Label objBreiteLabel;
    private TextField objBreiteField;
    private Label objCmLabel2;

    private VBox objectSelected;

    public MenuBarView() {
        // linke Seite
        undoRedo = new VBox();
        importExport = new VBox();

        leftSide = new GridPane();
        leftSide.setHgap(10);
        leftSide.setVgap(5);

        exportButton = new Button("export");
        importButton = new Button("import");
        undoButton = new Button("undo");
        redoButton = new Button("redo");

        leftSide.add(importButton, 0, 0);
        leftSide.add(exportButton, 1, 0);

        leftSide.add(undoButton, 0, 1);
        leftSide.add(redoButton, 1, 1);

        leftSide.getStyleClass().add("menu-bar-left-side");

        // when not selected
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
                breiteLabel, breiteField, cmLabel2);

        // Selected
        objectGrid = new GridPane();
        objectGrid.setHgap(10);
        objectGrid.setVgap(5);

        objektNameLabel = new Label("Stuhl:");
        objLaengeLabel = new Label("Länge:");
        objLaengeField = new TextField();
        objCmLabel1 = new Label("cm");
        objBreiteLabel = new Label("Breite:");
        objBreiteField = new TextField();
        objCmLabel2 = new Label("cm");
        winkelLabel = new Label("Winkel:");
        objWinkelField = new TextField();
        gradLabel = new Label("°");
        loeschenButton = new Button("löschen");

        objWinkelField.setPrefWidth(80);
        laengeField.setPrefWidth(80);
        breiteField.setPrefWidth(80);

        // Erste Zeile
        objectGrid.add(objektNameLabel, 0, 0);
        objectGrid.add(objLaengeLabel, 1, 0);
        objectGrid.add(objLaengeField, 2, 0);
        objectGrid.add(objCmLabel1, 3, 0);
        objectGrid.add(winkelLabel, 4, 0);
        objectGrid.add(objWinkelField, 5, 0);
        objectGrid.add(gradLabel, 6, 0);
        objectGrid.add(loeschenButton, 7, 0);

        objLaengeField.setPrefWidth(80);
        objBreiteField.setPrefWidth(80);

        // Zweite Zeile
        objectGrid.add(objBreiteLabel, 1, 1);
        objectGrid.add(objBreiteField, 2, 1);
        objectGrid.add(objCmLabel2, 3, 1);

        objectSelected = new VBox();
        objectSelected.getChildren().addAll(objectGrid);

        this.getChildren().addAll(leftSide, grundrissRow);
        this.setSpacing(10);
        this.getStyleClass().add("menu-bar-view");
    }

    public void switchViewElements(boolean selected) {
        this.getChildren().removeLast(); // Entferne das letzte Element

        if (selected) {
            this.getChildren().add(objectSelected);
        } else {
            this.getChildren().add(grundrissRow);
        }
    }

    // Getter-Methoden für die TextFields
    public TextField getObjLaengeField() {
        return objLaengeField;
    }

    public TextField getObjBreiteField() {
        return objBreiteField;
    }

    public TextField getObjWinkelField() {
        return objWinkelField;
    }

    public Button getExportButton() {
        return exportButton;
    }

    public Button getImportButton() {
        return importButton;
    }

    public Button getUndoButton() {
        return undoButton;
    }

    public Button getRedoButton() {
        return redoButton;
    }

    public Label getObjektNameLabel() {
        return objektNameLabel;
    }

    public Button getLoeschenButton() {
        return loeschenButton;
    }

    public TextField getLaengeField() {
        return laengeField;
    }

    public TextField getBreiteField() {
        return breiteField;
    }

}
