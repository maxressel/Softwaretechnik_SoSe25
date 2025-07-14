package de.hsrm.mi.raumplaner.ui.MenuBarUI;

import de.hsrm.mi.raumplaner.model.Moebelstueck;

/**
 * Interface für die Kommunikation zwischen MenuBarController und übergeordnetem
 * Controller
 */
public interface MenuBarListener {

    /**
     * Wird aufgerufen, wenn eine Längenänderung angefordert wird
     */
    void onLaengeChangeRequested(Moebelstueck moebelstueck, int newLaenge);

    /**
     * Wird aufgerufen, wenn eine Breitenänderung angefordert wird
     */
    void onBreiteChangeRequested(Moebelstueck moebelstueck, int newBreite);

    /**
     * Wird aufgerufen, wenn eine Winkeländerung angefordert wird
     */
    void onWinkelChangeRequested(Moebelstueck moebelstueck, double newWinkel);
}
