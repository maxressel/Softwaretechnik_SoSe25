package de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelSchabloneUI;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;

public class SchabloneView extends VBox {

    private Label schabloneNameLabel;
    private Button schabloneButton;
    private Paint paint;
    private String schabloneName;
    private int schabloneBreite;
    private int schabloneLaenge;
    private int stackability;

    public SchabloneView(String name, int breite, int laenge, int stackability, Paint paint) {
        this.schabloneName = name;
        this.schabloneBreite = breite;
        this.schabloneLaenge = laenge;
        this.paint = paint;
        this.stackability = stackability;
        schabloneButton = new Button(name);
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

    public Paint getPaint() {
        return paint;
    }

    public void setPaint(Paint paint) {
        this.paint = paint;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((schabloneName == null) ? 0 : schabloneName.hashCode());
        result = prime * result + schabloneBreite;
        result = prime * result + schabloneLaenge;
        result = prime * result + stackability;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        SchabloneView other = (SchabloneView) obj;
        if (schabloneName == null) {
            if (other.schabloneName != null)
                return false;
        } else if (!schabloneName.equals(other.schabloneName))
            return false;
        if (schabloneBreite != other.schabloneBreite)
            return false;
        if (schabloneLaenge != other.schabloneLaenge)
            return false;
        if (stackability != other.stackability)
            return false;
        return true;
    }

}
