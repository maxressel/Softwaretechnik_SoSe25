package de.hsrm.mi.raumplaner.ui.StartUI;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class StartView extends VBox {
    private Button startButton = new Button("Neuen Grundriss erstellen");

    public StartView() {

        this.getChildren().addAll(startButton);

    }

}
