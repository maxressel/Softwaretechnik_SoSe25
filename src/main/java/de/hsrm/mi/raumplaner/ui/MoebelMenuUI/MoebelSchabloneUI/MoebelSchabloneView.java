package de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelSchabloneUI;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MoebelSchabloneView extends VBox{

    private Label schabloneNameLabel;
    private Button schabloneButton;
    private String schabloneName;
    private int schabloneBreite;
    private int schabloneLaenge;
    private int stackability;

    public MoebelSchabloneView(String name, int breite, int laenge, int stackability){
        this.schabloneName = name;
        this.schabloneBreite = breite;
        this.schabloneLaenge = laenge;
        schabloneButton =  new Button(name);
        schabloneNameLabel = new Label(String.format("%s\n%d x %d", schabloneName, schabloneBreite, schabloneLaenge));
        this.getChildren().addAll(schabloneButton, schabloneNameLabel);
        this.setSpacing(5);
    }

    public Button getSchabloneButton() {
        return schabloneButton;
    }

    public Label getSchabloneNameLabel() {
        return schabloneNameLabel;
    }

    public void setSchabloneNameLabel(Label schabloneNameLabel) {
        this.schabloneNameLabel = schabloneNameLabel;
    }

    public int getSchabloneBreite() {
        return schabloneBreite;
    }

    public void setSchabloneBreite(int schabloneBreite) {
        this.schabloneBreite = schabloneBreite;
    }

    public int getSchabloneLaenge() {
        return schabloneLaenge;
    }

    public void setSchabloneLaenge(int schabloneLaenge) {
        this.schabloneLaenge = schabloneLaenge;
    }

    public String getSchabloneName() {
        return schabloneName;
    }

    public void setSchabloneName(String schabloneName) {
        this.schabloneName = schabloneName;
    }

    public int getStackability() {
        return stackability;
    }
    
}
