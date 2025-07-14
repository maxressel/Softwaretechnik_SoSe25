package de.hsrm.mi.raumplaner.ui.MenuBarUI;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Rectangle;

/**
 * Interface für die Kommunikation zwischen MenuBarController und übergeordnetem
 * Controller
 */
public interface MenuBarListener {

    /**
     * Wird aufgerufen, wenn eine Längenänderung angefordert wird
     */
    void onLaengeChangeRequested(Rectangle moebelstueck, int newLaenge);

    /**
     * Wird aufgerufen, wenn eine Breitenänderung angefordert wird
     */
    void onBreiteChangeRequested(Rectangle moebelstueck, int newBreite);

    /**
     * Wird aufgerufen, wenn eine Winkeländerung angefordert wird
     */
    void onWinkelChangeRequested(Rectangle moebelstueck, double newWinkel);

    void onGrundrissLaengeChangeRequested(Grundriss grundriss, int newLaenge);

    void onGrundrissBreiteChangeRequested(Grundriss grundriss, int newBreite);
}
