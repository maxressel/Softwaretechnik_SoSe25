package de.hsrm.mi.raumplaner.exceptions;

/**
 * Wird geworfen, wenn eine ungültige Rotation versucht wird.
 */
public class RotationException extends Exception {
    /**
     * Erzeugt eine neue RotationException mit einer Nachricht.
     *
     * @param message die Fehlermeldung
     */
    public RotationException(String message) {
        super(message);
    }

    /**
     * Erzeugt eine neue RotationException mit einer Nachricht und einer Ursache.
     *
     * @param message die Fehlermeldung
     * @param cause   die ursprüngliche Exception
     */
    public RotationException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Erzeugt eine neue RotationException ohne Nachricht.
     */
    public RotationException() {
        super();
    }
}
