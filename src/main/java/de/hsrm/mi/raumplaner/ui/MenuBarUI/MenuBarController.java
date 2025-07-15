package de.hsrm.mi.raumplaner.ui.MenuBarUI;

import java.nio.file.Path;

import de.hsrm.mi.raumplaner.commands.CommandManager;
import de.hsrm.mi.raumplaner.exceptions.MoveException;
import de.hsrm.mi.raumplaner.exceptions.ResizeException;
import de.hsrm.mi.raumplaner.exceptions.RotationException;
import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.ui.RaumplanerUI.RaumplanerViewController;
import de.hsrm.mi.raumplaner.utils.GrundrissImporterExporter;
import de.hsrm.mi.raumplaner.utils.Utils;

public class MenuBarController {

    private RaumplanerViewController rvc;
    private MenuBarView menubarView;
    private Rectangle currentMoebelstueck;
    private boolean listenersActive = false;
    private MenuBarListener menuBarListener;

    public MenuBarController(RaumplanerViewController rvc) {
        this.rvc = rvc;
        menubarView = new MenuBarView();
        setupTextFieldListeners();
        setupExportImportButton();
        setupUndoRedoButton();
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

    private void setupUndoRedoButton() {
        menubarView.getUndoButton().setOnMouseClicked(click -> {
            CommandManager.getInstance().undo();
            System.out.println("Undo");
        });
        menubarView.getRedoButton().setOnMouseClicked(click -> {
            CommandManager.getInstance().redo();
            System.out.println("Redo");
        });
    }

    /**
     * Hauptmethode für das Ändern der Ansicht - ersetzt die alte changeSelectedView
     * aus der View
     */
    public void changeSelectedView(boolean selected, Rectangle moebelstueck) {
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
    private void updateTextFieldsFromModel(Rectangle moebelstueck) {
        menubarView.getObjLaengeField().setText(String.valueOf(moebelstueck.getLaenge()));
        menubarView.getObjBreiteField().setText(String.valueOf(moebelstueck.getBreite()));
        menubarView.getObjWinkelField().setText(String.valueOf(moebelstueck.getWinkel()));
        menubarView.getObjektNameLabel().setText(moebelstueck.getName() + ":");
    }

    /**
     * Richtet die Listener für die TextFields ein
     */
    private void setupTextFieldListeners() {
        // Listener für Länge - bei Enter oder Focus Lost
        menubarView.getObjLaengeField().setOnAction(e -> {
            if (listenersActive && currentMoebelstueck != null) {
                try {
                    onLaengeChanged(menubarView.getObjLaengeField().getText());
                } catch (MoveException | ResizeException | RotationException e1) {
                    Utils.showInfo(rvc.getGrundrissView(), e1.getMessage());
                }
            }
        });
        menubarView.getObjLaengeField().focusedProperty().addListener((obs, oldFocus, newFocus) -> {
            if (!newFocus && listenersActive && currentMoebelstueck != null) {
                try {
                    onLaengeChanged(menubarView.getObjLaengeField().getText());
                } catch (MoveException | ResizeException | RotationException e1) {
                    Utils.showInfo(rvc.getGrundrissView(), e1.getMessage());
                }
            }
        });

        // Listener für Breite - bei Enter oder Focus Lost
        menubarView.getObjBreiteField().setOnAction(e -> {
            if (listenersActive && currentMoebelstueck != null) {
                try {
                    onBreiteChanged(menubarView.getObjBreiteField().getText());
                } catch (MoveException | ResizeException | RotationException e1) {
                    Utils.showInfo(rvc.getGrundrissView(), e1.getMessage());
                }
            }
        });
        menubarView.getObjBreiteField().focusedProperty().addListener((obs, oldFocus, newFocus) -> {
            if (!newFocus && listenersActive && currentMoebelstueck != null) {
                try {
                    onBreiteChanged(menubarView.getObjBreiteField().getText());
                } catch (MoveException | ResizeException | RotationException e1) {
                    Utils.showInfo(rvc.getGrundrissView(), e1.getMessage());
                }
            }
        });

        // Listener für Winkel - bei Enter oder Focus Lost
        menubarView.getObjWinkelField().setOnAction(e -> {
            if (listenersActive && currentMoebelstueck != null) {
                try {
                    onWinkelChanged(menubarView.getObjWinkelField().getText());
                } catch (MoveException | ResizeException | RotationException e1) {
                    Utils.showInfo(rvc.getGrundrissView(), e1.getMessage());
                }
            }
        });
        menubarView.getObjWinkelField().focusedProperty().addListener((obs, oldFocus, newFocus) -> {
            if (!newFocus && listenersActive && currentMoebelstueck != null) {
                try {
                    onWinkelChanged(menubarView.getObjWinkelField().getText());
                } catch (MoveException | ResizeException | RotationException e1) {
                    Utils.showInfo(rvc.getGrundrissView(), e1.getMessage());
                }
            }
        });

        // Listener für Grundriss Länge - bei Enter oder Focus Lost
        menubarView.getLaengeField().setOnAction(e -> {
            try {
                onGrundrissLaengeChanged(menubarView.getLaengeField().getText());
            } catch (ResizeException e1) {
                Utils.showInfo(rvc.getGrundrissView(), e1.getMessage());
            }
        });
        menubarView.getLaengeField().focusedProperty().addListener((obs, oldFocus, newFocus) -> {
            if (!newFocus) {
                try {
                    onGrundrissLaengeChanged(menubarView.getLaengeField().getText());
                } catch (ResizeException e1) {
                    Utils.showInfo(rvc.getGrundrissView(), e1.getMessage());
                }
            }
        });

        // Listener für Grundriss Breite - bei Enter oder Focus Lost
        menubarView.getBreiteField().setOnAction(e -> {
            try {
                onGrundrissBreiteChanged(menubarView.getBreiteField().getText());
            } catch (Exception e1) {
                Utils.showInfo(rvc.getGrundrissView(), e1.getMessage());
            }
        });
        menubarView.getBreiteField().focusedProperty().addListener((obs, oldFocus, newFocus) -> {
            if (!newFocus) {
                try {
                    onGrundrissBreiteChanged(menubarView.getBreiteField().getText());
                } catch (Exception e1) {
                    Utils.showInfo(rvc.getGrundrissView(), e1.getMessage());
                }
            }
        });

    }

    /**
     * Wird aufgerufen, wenn sich die Länge ändert
     * 
     * @throws RotationException
     * @throws ResizeException
     * @throws MoveException
     *                           Überprüft Eingabe vor weitergebung an Controller
     */
    private void onLaengeChanged(String newValue) throws MoveException, ResizeException, RotationException {
        try {
            // Leere oder null Werte ignorieren - TextField auf alten Wert zurücksetzen
            if (newValue == null || newValue.trim().isEmpty()) {
                menubarView.getObjLaengeField().setText(String.valueOf(currentMoebelstueck.getLaenge()));
                return;
            }

            int laenge = Integer.parseInt(newValue);
            if (laenge > 0 && menuBarListener != null && currentMoebelstueck != null) {
                menuBarListener.onLaengeChangeRequested(currentMoebelstueck, laenge);
            } else {
                // Ungültiger Wert (z.B. <= 0) - TextField auf alten Wert zurücksetzen
                menubarView.getObjLaengeField().setText(String.valueOf(currentMoebelstueck.getLaenge()));
            }
        } catch (NumberFormatException e) {
            // Ungültige Eingaben - TextField auf alten Wert zurücksetzen
            menubarView.getObjLaengeField().setText(String.valueOf(currentMoebelstueck.getLaenge()));
        }
    }

    /**
     * Wird aufgerufen, wenn sich die Breite ändert
     * 
     * @throws RotationException
     * @throws ResizeException
     * @throws MoveException
     */
    private void onBreiteChanged(String newValue) throws MoveException, ResizeException, RotationException {
        try {
            // Leere oder null Werte ignorieren - TextField auf alten Wert zurücksetzen
            if (newValue == null || newValue.trim().isEmpty()) {
                menubarView.getObjBreiteField().setText(String.valueOf(currentMoebelstueck.getBreite()));
                return;
            }

            int breite = Integer.parseInt(newValue);
            if (breite > 0 && menuBarListener != null && currentMoebelstueck != null) {
                menuBarListener.onBreiteChangeRequested(currentMoebelstueck, breite);
            } else {
                // Ungültiger Wert (z.B. <= 0) - TextField auf alten Wert zurücksetzen
                menubarView.getObjBreiteField().setText(String.valueOf(currentMoebelstueck.getBreite()));
            }
        } catch (NumberFormatException e) {
            // Ungültige Eingaben - TextField auf alten Wert zurücksetzen
            menubarView.getObjBreiteField().setText(String.valueOf(currentMoebelstueck.getBreite()));
        }
    }

    /**
     * Wird aufgerufen, wenn sich der Winkel ändert
     * 
     * @throws RotationException
     * @throws ResizeException
     * @throws MoveException
     */
    private void onWinkelChanged(String newValue) throws MoveException, ResizeException, RotationException {
        try {
            // Leere oder null Werte ignorieren - alten Wert beibehalten
            if (newValue == null || newValue.trim().isEmpty()) {
                menubarView.getObjWinkelField().setText(String.valueOf(currentMoebelstueck.getWinkel()));
                return;
            }

            double winkel = Double.parseDouble(newValue);
            if (menuBarListener != null && currentMoebelstueck != null) {
                menuBarListener.onWinkelChangeRequested(currentMoebelstueck, winkel);
            }
        } catch (NumberFormatException e) {
            // Ungültige Eingaben - TextField auf alten Wert zurücksetzen
            menubarView.getObjWinkelField().setText(String.valueOf(currentMoebelstueck.getWinkel()));
        }
    }

    /**
     * Wird aufgerufen, wenn sich die Grundriss-Länge ändert
     * 
     * @throws ResizeException
     */
    private void onGrundrissLaengeChanged(String newValue) throws ResizeException {
        try {
            // Leere oder null Werte ignorieren - TextField auf alten Wert zurücksetzen
            if (newValue == null || newValue.trim().isEmpty()) {
                if (rvc != null) {
                    menubarView.getLaengeField()
                            .setText(String.valueOf(rvc.getGrundriss().getLaenge()));
                }
                return;
            }

            int laenge = Integer.parseInt(newValue);
            if (laenge > 0 && menuBarListener != null && rvc != null) {
                menuBarListener.onGrundrissLaengeChangeRequested(rvc.getGrundriss(), laenge);
            } else {
                // Ungültiger Wert - TextField zurücksetzen
                if (rvc != null) {
                    menubarView.getLaengeField()
                            .setText(String.valueOf(rvc.getGrundriss().getLaenge()));
                    Utils.showInfo(rvc.getGrundrissView(), "Ungültiger Wert");
                }
            }
        } catch (Exception e) {
            // Ungültige Eingaben - TextField zurücksetzen
            if (rvc != null) {
                menubarView.getLaengeField()
                        .setText(String.valueOf(rvc.getGrundriss().getLaenge()));
                Utils.showInfo(rvc.getGrundrissView(), "Ungültiger Wert");
            }
        }
    }

    /**
     * Wird aufgerufen, wenn sich die Grundriss-Breite ändert
     * 
     * @throws ResizeException
     */
    private void onGrundrissBreiteChanged(String newValue) throws ResizeException {
        try {
            // Leere oder null Werte ignorieren - TextField auf alten Wert zurücksetzen
            if (newValue == null || newValue.trim().isEmpty()) {
                if (rvc != null) {
                    menubarView.getBreiteField()
                            .setText(String.valueOf(rvc.getGrundriss().getBreite()));
                }
                return;
            }

            int breite = Integer.parseInt(newValue);
            if (breite > 0 && menuBarListener != null && rvc != null) {
                menuBarListener.onGrundrissBreiteChangeRequested(rvc.getGrundriss(), breite);
            } else {
                // Ungültiger Wert - TextField zurücksetzen
                if (rvc != null) {
                    menubarView.getBreiteField()
                            .setText(String.valueOf(rvc.getGrundriss().getBreite()));
                }
            }
        } catch (Exception e) {
            // Ungültige Eingaben - TextField zurücksetzen
            if (rvc != null) {
                menubarView.getBreiteField()
                        .setText(String.valueOf(rvc.getGrundriss().getBreite()));
                Utils.showInfo(rvc.getGrundrissView(), "Ungültiger Wert");

            }
        }
    }

    /**
     * Aktualisiert die Grundriss-TextFields mit den aktuellen Werten
     */
    public void updateGrundrissFields() {
        if (rvc != null) {
            Grundriss grundriss = rvc.getGrundriss();
            listenersActive = false; // Listener temporär deaktivieren

            menubarView.getLaengeField().setText(String.valueOf(grundriss.getLaenge()));
            menubarView.getBreiteField().setText(String.valueOf(grundriss.getBreite()));

            listenersActive = true; // Listener wieder aktivieren
        }
    }

    private void showValidationError(String message) {
        // Einfache Konsolen-Ausgabe oder Alert - je nach Präferenz
        System.err.println("Validierungsfehler: " + message);
    }

    /**
     * Getter für das aktuelle Möbelstück
     */
    public Rectangle getCurrentMoebelstueck() {
        return currentMoebelstueck;
    }

    /**
     * Prüft, ob die Listener aktiv sind
     */
    public boolean areListenersActive() {
        return listenersActive;
    }

}
