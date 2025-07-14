package de.hsrm.mi.raumplaner.ui.GrundrissUI;

import java.util.ArrayList;
import java.util.List;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;

public class GrundrissController {

    private GrundrissView grundrissView;
    private RectangleView selectedRectangle;
    private List<RectangleView> moebelViews;

    public GrundrissController() {
        this.grundrissView = new GrundrissView(Grundriss.getInstance());
        this.moebelViews = new ArrayList<>();

        grundrissView.getGrundrissRectangleView().setOnMousePressed(event -> {
            // Deselektiere das aktuell ausgewählte Rechteck
            if (selectedRectangle != null) {
                selectedRectangle.setHighlight(false);
                selectedRectangle.getSelectedProperty().set(false);
                selectedRectangle = null; // Kein Rechteck mehr ausgewählt
            }
        });

    }

    public void addRectangle(RectangleView rectangleView, Moebelstueck moebelstueck) {
        // Rechteck zur View hinzufügen
        grundrissView.addRectangleView(rectangleView);

        // Mapping zwischen Möbelstück und View speichern
        moebelViews.add(rectangleView);

        // Klick-Event registrieren
        rectangleView.setOnMouseClicked(event -> {
            if (!rectangleView.wasDragged()) {
                handleRectangleClick(rectangleView);
            }
        });
    }

    /**
     * Überladene Methode für Abwärtskompatibilität
     */
    public void addRectangle(RectangleView rectangleView) {
        addRectangle(rectangleView, null);
    }

    /**
     * Aktualisiert die RectangleView für ein bestimmtes Möbelstück
     */
    public void updateRectangleViewForMoebelstueck(Moebelstueck moebelstueck) {
        RectangleView rectangleView = moebelViews.stream().filter(e -> e.getRectangle().equals(moebelstueck))
                .findFirst().orElse(null); // moebelToViews.get(moebelstueck);
        if (rectangleView != null) {
            rectangleView.updateFromModel();
        }
    }

    private void handleRectangleClick(RectangleView rectangleView) {
        // Prüfen, ob das Rechteck bereits ausgewählt ist
        if (rectangleView == selectedRectangle) {
            // Deselektion: Hervorhebung entfernen
            selectedRectangle.setHighlight(false);
            rectangleView.getSelectedProperty().set(false);
            selectedRectangle = null; // Kein Rechteck mehr ausgewählt
        } else {
            // Neue Auswahl: Vorheriges Rechteck deselektieren
            if (selectedRectangle != null) {
                selectedRectangle.setHighlight(false);
                selectedRectangle.getSelectedProperty().set(false);
            }
            // Aktuelles Rechteck hervorheben
            selectedRectangle = rectangleView;
            rectangleView.getSelectedProperty().set(true);
            selectedRectangle.setHighlight(true);
        }
    }

    /**
     * Entfernt ein Möbelstück aus der View
     */
    public void removeMoebelstueck(Rectangle moebelstueck) {
        // RectangleView finden
        RectangleView rectangleView = moebelViews.stream()
                .filter(view -> view.getRectangle().equals(moebelstueck))
                .findFirst()
                .orElse(null);

        if (rectangleView != null) {
            // Prüfen ob das zu löschende Element gerade ausgewählt ist
            if (selectedRectangle == rectangleView) {
                selectedRectangle = null; // Auswahl zurücksetzen
            }

            // Aus der View entfernen
            grundrissView.getRectangles().remove(rectangleView);

            // Aus der internen Liste entfernen
            moebelViews.remove(rectangleView);

            grundrissView.refresh();
        }
    }

    public GrundrissView getGrundrissView() {
        return grundrissView;
    }

    public void setGrundrissView(GrundrissView grundrissView) {
        this.grundrissView = grundrissView;
    }

    public RectangleView getSelectedRectangle() {
        return selectedRectangle;
    }

}
