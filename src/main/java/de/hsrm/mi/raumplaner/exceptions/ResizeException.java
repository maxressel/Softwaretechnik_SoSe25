package de.hsrm.mi.raumplaner.exceptions;

public class ResizeException extends Exception {
    /**
     * Erzeugt eine neue ResizeException mit einer Nachricht.
     *
     * @param message die Fehlermeldung
     */
    public ResizeException(String message) {
        super(message);
    }

    /**
     * Erzeugt eine neue ResizeException mit einer Nachricht und einer Ursache.
     *
     * @param message die Fehlermeldung
     * @param cause   die ursprüngliche Exception
     */
    public ResizeException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Erzeugt eine neue ResizeException ohne Nachricht.
     */
    public ResizeException() {
        super();
    }
}
