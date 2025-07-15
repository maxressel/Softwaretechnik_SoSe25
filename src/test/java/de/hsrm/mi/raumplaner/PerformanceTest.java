package de.hsrm.mi.raumplaner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import de.hsrm.mi.raumplaner.exceptions.RotationException;
import de.hsrm.mi.raumplaner.model.Fenster;
import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.model.Tuer;
import de.hsrm.mi.raumplaner.model.Wand;
import de.hsrm.mi.raumplaner.ui.RaumplanerUI.RaumplanerViewController;
import javafx.scene.paint.Paint;

public class PerformanceTest {

    private static final Paint TEST_PAINT = Paint.valueOf("#00ff00");

    RaumplanerViewController rvc = new RaumplanerViewController();
    Grundriss grundriss = Grundriss.getInstance();
    Rectangle wand = new Wand("Wand", 100, 50, 100, null, new Position(100, 100), TEST_PAINT);
    Rectangle tuer = new Tuer("Tür", 1000, 100, 10, null, new Position(100, 100), TEST_PAINT);
    Rectangle fenster = new Fenster("Fenster", 101, 130, 10, null, new Position(100, 100), TEST_PAINT);
    Rectangle tisch = new Moebelstueck("Tisch", 10, 50, 100, null, new Position(100, 100), TEST_PAINT);

    @Test
    void testHandlesLargeNumberOfObjects() {
        for (int i = 0; i < 500; i++) {
            rvc.addMoebelstueck(wand, TEST_PAINT);
            rvc.addMoebelstueck(tuer, TEST_PAINT);
            rvc.addMoebelstueck(fenster, TEST_PAINT);
            rvc.addMoebelstueck(tisch, TEST_PAINT);
            assertEquals((i + 1) * 4, grundriss.getChildren().size());
        }
    }

    @Test
    void testMaxPositionValues() {
        for (int i = 0; i < 100; i++) {
            int x = Integer.MAX_VALUE / 1000 * i;
            int y = Integer.MAX_VALUE / 1000 * i;
            rvc.addMoebelstueck(tisch, TEST_PAINT);
            ((Moebelstueck) tisch).setPosition(new Position(x, y));
            assertEquals(new Position(x, y), ((Moebelstueck) tisch).getPosition());
            rvc.deleteMoebelstueck(tisch);
        }
    }

    @Test
    void testRotateManyMoebelstuecke() {
        for (int i = 0; i < 100; i++) {
            Moebelstueck moebel = new Moebelstueck("Drehstuhl", Integer.MAX_VALUE, 10, 10, null, new Position(150, 150),
                    TEST_PAINT);
            rvc.addMoebelstueck(moebel, TEST_PAINT);
            try {
                rvc.rotate(moebel, 17);
            } catch (RotationException e) {
                fail("RotationException should not have been thrown: " + e.getMessage());
            }
            assertEquals(17, moebel.getWinkel());
            rvc.deleteMoebelstueck(moebel);
        }
    }

    @BeforeAll
    static void initJfxRuntime() throws InterruptedException {
        JavaFXInitializer.initialize();
    }
}
