package de.hsrm.mi.raumplaner.ui.MenuBarUI;

import javafx.scene.control.Button;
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

    private HBox rightSide;


    public MenuBarView() {
        undoRedo = new VBox();
        importExport = new VBox();

        exportButton = new Button("export");
        importButton = new Button("import");
        undoButton = new Button("undo");
        redoButton = new Button("redo");

        undoRedo.getChildren().addAll(undoButton, redoButton);
        importExport.getChildren().addAll(importButton, exportButton);

        leftSide = new HBox();

        leftSide.getChildren().addAll(undoRedo, importExport);

        this.getChildren().addAll(leftSide);
    }

    

}
