package de.hsrm.mi.raumplaner;

import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.ui.RaumplanerUI.RaumplanerViewController;
import javafx.application.Platform;
import javafx.scene.paint.Paint;

public class RaumplanerTest {

    private RaumplanerViewController rvc = new RaumplanerViewController();

    @Test
    public void testAddMoebelstueck() {
        Moebelstueck tisch = new Moebelstueck("Tich", 10, 50, 100, null, new Position(0, 0), Paint.valueOf("#ff0000"));
        rvc.addMoebelstueck(tisch, tisch.getPaint());

        // Check, ob Datenmodell korrekt ist
        assertTrue(rvc.getGrundriss().getChildren().contains(tisch));

        // Check, ob GrundrissView korrekte Daten enthält
        assertTrue(rvc.getGrundrissView().getRectangles().stream().map(view -> view.getRectangle()).toList()
                .contains(tisch));
    }

    @Test
    public void testDeleteMoebelstueck() {
        Moebelstueck stuhl = new Moebelstueck("Stuhl", 100, 5, 5, null, new Position(0, 0), Paint.valueOf("#ff0000"));
        rvc.addMoebelstueck(stuhl, stuhl.getPaint());
        rvc.deleteMoebelstueck(stuhl);

        // Check, ob Datenmodell korrekt ist
        assertFalse(rvc.getGrundriss().getChildren().contains(stuhl));

        // Check, ob GrundrissView korrekte Daten enthält
        assertFalse(rvc.getGrundrissView().getRectangles().stream().map(view -> view.getRectangle()).toList()
                .contains(stuhl));
    }

    @Test
    public void testPositionMoebelstueck() {
        Moebelstueck teppich = new Moebelstueck("Teppich", 0, 200, 200, null, new Position(0, 0),
                Paint.valueOf("#855252ff"));
        rvc.addMoebelstueck(teppich, teppich.getPaint());
        teppich.setPosition(new Position(100, 100));
        rvc.getGrundrissView().syncRectanglesViews(rvc.getGrundriss());

        assertEquals(100, teppich.getPosition().getX());
        assertEquals(100, teppich.getPosition().getY());
    }

    @Test
    public void testRotateMoebelstueck() throws InterruptedException {
        Moebelstueck teppich = new Moebelstueck("Teppich", 0, 200, 200, null, new Position(0, 0),
                Paint.valueOf("#855252ff"));
        // rvc.addMoebelstueck(teppich, teppich.getPaint());
        // rvc.rotate(teppich, 90);
        // assertEquals(90, teppich.getWinkel());

        // rvc.rotate(teppich, 90);
        // assertEquals(180, teppich.getWinkel());

        // rvc.rotate(teppich, 180);
        // assertEquals(180 + 180, teppich.getWinkel());
    }

    @BeforeAll
    public static void initJfxRuntime() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.startup(latch::countDown); // Startet JavaFX-Anwendung
        latch.await(); // wartet, bis FX-Thread läuft
    }
}
