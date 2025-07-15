package de.hsrm.mi.raumplaner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import javafx.scene.paint.Paint;

public class InitMoebelstueckTest {

    @Test
    void testConstructorAndGetters() {
        Moebelstueck tisch = new Moebelstueck("Tich", 10, 50, 100, null, new Position(0, 0), Paint.valueOf("#ff0000"));
        assertEquals("Tich", tisch.getName());
        assertEquals(50, tisch.getBreite());
        assertEquals(100, tisch.getLaenge());
    }

    @Test
    void testSetPosition() {
        Moebelstueck stuhl = new Moebelstueck("stuhl", 10, 30, 30, null, new Position(0, 0),
                javafx.scene.paint.Paint.valueOf("#ff0000"));
        stuhl.setPosition(new Position(10, 15));
        assertEquals(10, stuhl.getPosition().getX());
        assertEquals(15, stuhl.getPosition().getY());
    }
}
