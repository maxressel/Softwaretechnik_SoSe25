package de.hsrm.mi.raumplaner.ui.GrundrissUI;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class GrundrissController {

    private GrundrissView grundrissView;
    private RectangleView selectedRectangle;
    private BooleanProperty selected = new SimpleBooleanProperty(false);;

    public GrundrissController() {
        this.grundrissView = new GrundrissView(Grundriss.getInstance());

        grundrissView.getGrundrissRectangleView().setOnMouseClicked(event -> {

            // Deselektiere das aktuell ausgewählte Rechteck
            if (selectedRectangle != null) {
                selectedRectangle.setHighlight(false);
                selected.setValue(false);
                selectedRectangle = null; // Kein Rechteck mehr ausgewählt
            }

        });

    }

    public void addRectangle(RectangleView rectangleView) {
        // Rechteck zur View hinzufügen
        grundrissView.addRectangleView(rectangleView);

        // Klick-Event registrieren
        rectangleView.setOnMouseClicked(event -> {
            if (!rectangleView.wasDragged()) {
                handleRectangleClick(rectangleView);
            }
        });
    }

    private void handleRectangleClick(RectangleView rectangleView) {
        // Prüfen, ob das Rechteck bereits ausgewählt ist
        if (rectangleView == selectedRectangle) {
            // Deselektion: Hervorhebung entfernen
            selectedRectangle.setHighlight(false);
            selected.setValue(false);
            selectedRectangle = null; // Kein Rechteck mehr ausgewählt
        } else {
            // Neue Auswahl: Vorheriges Rechteck deselektieren
            if (selectedRectangle != null) {
                selectedRectangle.setHighlight(false);
            }
            // Aktuelles Rechteck hervorheben
            selectedRectangle = rectangleView;
            selected.setValue(true);
            selectedRectangle.setHighlight(true);
        }
    }

    public GrundrissView getGrundrissView() {
        return grundrissView;
    }

    public void setGrundrissView(GrundrissView grundrissView) {
        this.grundrissView = grundrissView;
    }

    public boolean isSelected() {
        return selected.getValue();
    }

    public BooleanProperty getSelectedProperty(){
        return selected;
    }

    public RectangleView getSelectedRectangle() {
        return selectedRectangle;
    }

    

    
}
