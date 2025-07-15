package de.hsrm.mi.raumplaner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import de.hsrm.mi.raumplaner.exceptions.RotationException;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.ui.RaumplanerUI.RaumplanerViewController;
import javafx.scene.paint.Paint;

public class ModifyMoebelstueckTest {

    RaumplanerViewController rvc = new RaumplanerViewController();
    Moebelstueck tisch = new Moebelstueck("Tich", 10, 50, 100, null, new Position(0, 0), Paint.valueOf("#ff0000"));
    Moebelstueck stuhl = new Moebelstueck("Stuhl", 100, 5, 5, null, new Position(0, 0), Paint.valueOf("#ff0000"));
    Moebelstueck teppich = new Moebelstueck("Teppich", 0, 200, 200, null, new Position(0, 0),
            Paint.valueOf("#855252ff"));

    @Test
    void testAddAndDeleteMoebelstueck() {
        rvc.addMoebelstueck(tisch, tisch.getPaint());

        // Check, ob Datenmodell korrekt ist
        assertTrue(rvc.getGrundriss().getChildren().contains(tisch));

        // Check, ob GrundrissView korrekte Daten enthält
        assertTrue(rvc.getGrundrissView().getRectangles().stream().map(view -> view.getRectangle()).toList()
                .contains(tisch));

        rvc.addMoebelstueck(stuhl, stuhl.getPaint());
        rvc.deleteMoebelstueck(tisch);
        rvc.deleteMoebelstueck(stuhl);

        // Check, ob Datenmodell korrekt ist
        assertFalse(rvc.getGrundriss().getChildren().contains(stuhl));
        assertFalse(rvc.getGrundriss().getChildren().contains(tisch));

        // Check, ob GrundrissView korrekte Daten enthält
        assertFalse(rvc.getGrundrissView().getRectangles().stream().map(view -> view.getRectangle()).toList()
                .contains(stuhl));
        assertFalse(rvc.getGrundrissView().getRectangles().stream().map(view -> view.getRectangle()).toList()
                .contains(tisch));

        // Es dürfte keine Objekte mehr geben
        assertTrue(rvc.getGrundriss().getChildren().isEmpty());
    }

    @Test
    void testRotateMoebelstueck() throws InterruptedException {
        rvc.addMoebelstueck(teppich, teppich.getPaint());
        try {
            rvc.rotate(teppich, 90);
        } catch (RotationException e) {
            fail("RotationException should not have been thrown: " + e.getMessage());
        }
        assertEquals(90, teppich.getWinkel()); // geht

        try {
            rvc.rotate(teppich, 90);
        } catch (RotationException e) {
            fail("RotationException should not have been thrown: " + e.getMessage());
        }
        assertEquals(180, teppich.getWinkel()); // geht
        assertThrows(RotationException.class, () -> rvc.rotate(teppich, 45));
        rvc.deleteMoebelstueck(teppich);
    }

    @Test
    void testPositionMoebelstueck() {
        rvc.addMoebelstueck(teppich, teppich.getPaint());
        teppich.setPosition(new Position(100, 100));
        rvc.getGrundrissView().syncRectanglesViews(rvc.getGrundriss());

        assertEquals(100, teppich.getPosition().getX());
        assertEquals(100, teppich.getPosition().getY());
        rvc.deleteMoebelstueck(teppich);
    }

    @BeforeAll
    static void initJfxRuntime() throws InterruptedException {
        JavaFXInitializer.initialize();
    }
}
