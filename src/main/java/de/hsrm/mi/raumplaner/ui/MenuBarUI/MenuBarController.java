package de.hsrm.mi.raumplaner.ui.MenuBarUI;

import java.nio.file.Path;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.ui.RaumplanerUI.RaumplanerViewController;
import de.hsrm.mi.raumplaner.utils.GrundrissImporterExporter;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;

public class MenuBarController {

    private RaumplanerViewController rvc;
    private MenuBarView menubarView;
    private Moebelstueck currentMoebelstueck;
    private boolean listenersActive = false;
    private MenuBarListener menuBarListener;

    public MenuBarController(RaumplanerViewController rvc) {
        this.rvc = rvc;
        menubarView = new MenuBarView();
        setupTextFieldListeners();
        setupExportImportButton();
    }

    public MenuBarView getMenubarView() {
        return menubarView;
    }

    public void setMenubarView(MenuBarView menubarView) {
        this.menubarView = menubarView;
    }

    /**
     * Setzt den Listener für Model-Änderungsanfragen
     */
    public void setMenuBarListener(MenuBarListener listener) {
        this.menuBarListener = listener;
    }

    private void setupExportImportButton() {
        menubarView.getExportButton().setOnMouseClicked(click -> {
            GrundrissImporterExporter.exportData(Path.of("raumplaner.json"));
            System.out.println("Exportiert");
        });
        menubarView.getImportButton().setOnMouseClicked(click -> {
            GrundrissImporterExporter.importData(Path.of("raumplaner.json"));
            rvc.getGrundrissView().syncRectanglesViews(Grundriss.getInstance());
            System.out.println("Importiert");
        });
    }

    /**
     * Hauptmethode für das Ändern der Ansicht - ersetzt die alte changeSelectedView
     * aus der View
     */
    public void changeSelectedView(boolean selected, Moebelstueck moebelstueck) {
        // Zuerst immer Listener deaktivieren, um ungewollte Updates zu vermeiden
        this.listenersActive = false;

        // View-spezifische Logik: UI-Elemente austauschen
        menubarView.switchViewElements(selected);

        if (selected) {
            // Controller-Logik: Möbelstück setzen
            this.currentMoebelstueck = moebelstueck;

            // Controller-Logik: TextFields mit Werten befüllen (während Listener
            // deaktiviert sind)
            updateTextFieldsFromModel(moebelstueck);

            // Listener erst NACH dem Update der TextFields aktivieren
            this.listenersActive = true;
        } else {
            // Controller-Logik: Komplett deaktivieren
            this.currentMoebelstueck = null;
            // listenersActive bleibt false
        }
    }

    /**
     * Aktualisiert die TextFields mit den Werten aus dem Möbelstück
     */
    private void updateTextFieldsFromModel(Moebelstueck moebelstueck) {
        menubarView.getObjLaengeField().setText(String.valueOf(moebelstueck.getLaenge()));
        menubarView.getObjBreiteField().setText(String.valueOf(moebelstueck.getBreite()));
        menubarView.getObjWinkelField().setText(String.valueOf(moebelstueck.getWinkel()));
        menubarView.getObjektNameLabel().setText(String.valueOf(moebelstueck.getName()));
    }

    /**
     * Richtet die Listener für die TextFields ein
     */
    private void setupTextFieldListeners() {
        // Listener für Länge
        menubarView.getObjLaengeField().textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                if (listenersActive && currentMoebelstueck != null) {
                    onLaengeChanged(newValue);
                }
            }
        });

        // Listener für Breite
        menubarView.getObjBreiteField().textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                if (listenersActive && currentMoebelstueck != null) {
                    onBreiteChanged(newValue);
                }
            }
        });

        // Listener für Winkel
        menubarView.getObjWinkelField().textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                if (listenersActive && currentMoebelstueck != null) {
                    onWinkelChanged(newValue);
                }
            }
        });
    }

    /**
     * Wird aufgerufen, wenn sich die Länge ändert
     */
    private void onLaengeChanged(String newValue) {
        try {
            int laenge = Integer.parseInt(newValue);
            if (laenge > 0 && menuBarListener != null && currentMoebelstueck != null) {
                menuBarListener.onLaengeChangeRequested(currentMoebelstueck, laenge);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    /**
     * Wird aufgerufen, wenn sich die Breite ändert
     */
    private void onBreiteChanged(String newValue) {
        try {
            int breite = Integer.parseInt(newValue);
            if (breite > 0 && menuBarListener != null && currentMoebelstueck != null) {
                menuBarListener.onBreiteChangeRequested(currentMoebelstueck, breite);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    /**
     * Wird aufgerufen, wenn sich der Winkel ändert
     */
    private void onWinkelChanged(String newValue) {
        try {
            double winkel = Double.parseDouble(newValue);
            if (winkel >= 0 && winkel < 360 && menuBarListener != null && currentMoebelstueck != null) {
                menuBarListener.onWinkelChangeRequested(currentMoebelstueck, winkel);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    /**
     * Getter für das aktuelle Möbelstück
     */
    public Moebelstueck getCurrentMoebelstueck() {
        return currentMoebelstueck;
    }

    /**
     * Prüft, ob die Listener aktiv sind
     */
    public boolean areListenersActive() {
        return listenersActive;
    }

}
