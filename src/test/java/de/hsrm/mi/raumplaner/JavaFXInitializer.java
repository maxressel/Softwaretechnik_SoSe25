package de.hsrm.mi.raumplaner;

import java.util.concurrent.CountDownLatch;

import javafx.application.Platform;

public class JavaFXInitializer {
    private static boolean initialized = false;

    public static synchronized void initialize() throws InterruptedException {
        if (!initialized) {
            CountDownLatch latch = new CountDownLatch(1);
            Platform.startup(latch::countDown); // Startet JavaFX-Anwendung
            latch.await(); // wartet, bis FX-Thread läuft
            initialized = true;
        }
    }
}
