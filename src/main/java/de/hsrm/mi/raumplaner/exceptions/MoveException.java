package de.hsrm.mi.raumplaner.exceptions;

/**
 * Wird geworfen, wenn eine ungültige Bewegung (Move) versucht wird.
 */
public class MoveException extends Exception {
    /**
     * Erzeugt eine neue MoveException mit einer Nachricht.
     *
     * @param message die Fehlermeldung
     */
    public MoveException(String message) {
        super(message);
    }

    /**
     * Erzeugt eine neue MoveException mit einer Nachricht und einer Ursache.
     *
     * @param message die Fehlermeldung
     * @param cause   die ursprüngliche Exception
     */
    public MoveException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Erzeugt eine neue MoveException ohne Nachricht.
     */
    public MoveException() {
        super();
    }
}
