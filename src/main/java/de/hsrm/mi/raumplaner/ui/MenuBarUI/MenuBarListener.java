package de.hsrm.mi.raumplaner.ui.MenuBarUI;

import de.hsrm.mi.raumplaner.exceptions.MoveException;
import de.hsrm.mi.raumplaner.exceptions.ResizeException;
import de.hsrm.mi.raumplaner.exceptions.RotationException;
import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Rectangle;

/**
 * Interface für die Kommunikation zwischen MenuBarController und übergeordnetem
 * Controller
 */
public interface MenuBarListener {

        /**
         * Wird aufgerufen, wenn eine Längenänderung angefordert wird
         * 
         * @throws RotationException
         * @throws ResizeException
         * @throws MoveException
         */
        void onLaengeChangeRequested(Rectangle moebelstueck, int newLaenge)
                        throws MoveException, ResizeException, RotationException;

        /**
         * Wird aufgerufen, wenn eine Breitenänderung angefordert wird
         * 
         * @throws RotationException
         * @throws ResizeException
         * @throws MoveException
         */
        void onBreiteChangeRequested(Rectangle moebelstueck, int newBreite)
                        throws MoveException, ResizeException, RotationException;

        /**
         * Wird aufgerufen, wenn eine Winkeländerung angefordert wird
         * 
         * @throws RotationException
         * @throws ResizeException
         * @throws MoveException
         */
        void onWinkelChangeRequested(Rectangle moebelstueck, double newWinkel)
                        throws MoveException, ResizeException, RotationException;

        /**
         * Wird aufgerufen, wenn eine Winkeländerung angefordert wird
         * 
         * @throws ResizeException
         * 
         */
        void onGrundrissLaengeChangeRequested(Grundriss grundriss, int newLaenge)
                        throws ResizeException;

        /**
         * Wird aufgerufen, wenn eine Breitenänderung am Grundriss angefordert wird
         * 
         * @throws ResizeException
         * 
         */
        void onGrundrissBreiteChangeRequested(Grundriss grundriss, int newBreite)
                        throws ResizeException;
}
