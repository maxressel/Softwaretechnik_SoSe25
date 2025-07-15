package de.hsrm.mi.raumplaner;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import de.hsrm.mi.raumplaner.model.Fenster;
import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.model.Tuer;
import de.hsrm.mi.raumplaner.model.Wand;
import de.hsrm.mi.raumplaner.utils.Utils;
import javafx.scene.paint.Paint;

/**
 * Testet Funktionsweisen und Berechnungen von
 * {@link de.hsrm.mi.raumplaner.utils.Utils}
 */
public class UtilsTest {

    private static final Paint TEST_PAINT = Paint.valueOf("#00ff00");

    Grundriss grundriss = Grundriss.getInstance();
    Rectangle wand = new Wand("Wand", 100, 50, 100, null, new Position(100, 100), TEST_PAINT);
    Rectangle wand2 = new Wand("Wand 2", 100, 50, 100, null, new Position(100, 100), TEST_PAINT);
    Rectangle tuer = new Tuer("Tür", 1000, 100, 10, null, new Position(100, 100), TEST_PAINT);
    Rectangle fenster = new Fenster("Fenster", 101, 130, 10, null, new Position(0, 0), TEST_PAINT);
    Rectangle tisch = new Moebelstueck("Tisch", 10, 50, 100, null, new Position(100, 100), TEST_PAINT);
    Rectangle teppich = new Moebelstueck("Teppich", 0, 200, 100, null, new Position(100, 100), TEST_PAINT);

    @Test
    void testStackabilityMoebel() {
        assertTrue(Utils.canBeStackedOn(tisch, teppich));
        assertFalse(Utils.canBeStackedOn(teppich, tisch));
    }

    @Test
    void testStackabilityWaendeUndTueren() {
        assertTrue(Utils.canBeStackedOn(wand2, wand)); // Wand auf Wand -> true
        assertTrue(Utils.canBeStackedOn(wand, wand2)); // Wand auf Wand -> true

        assertTrue(Utils.canBeStackedOn(tuer, wand)); // Türen auf Wand -> true
        assertFalse(Utils.canBeStackedOn(wand, tuer)); // Wände auf Türen -> false

        assertTrue(Utils.canBeStackedOn(wand, grundriss)); // Wand nur auf grundriss -> true
        assertFalse(Utils.canBeStackedOn(wand, tuer)); // Wand nur auf grundriss -> false
        assertFalse(Utils.canBeStackedOn(wand, fenster)); // Wand nur auf grundriss -> false
    }

    @Test
    void testStackabilityFenster() {
        assertFalse(Utils.canBeStackedOn(fenster, wand)); // Fenster auf Wand -> false
        assertFalse(Utils.canBeStackedOn(wand, fenster)); // Wand auf Fenster -> false
        assertTrue(Utils.canBeStackedOn(fenster, grundriss)); // Fenster auf Grundriss -> true
    }

    @Test
    void test() {
        List<Rectangle> alle = (List<Rectangle>) grundriss.getChildren();
        assertTrue(Utils.canPlace(wand, alle, grundriss)); // true
        assertTrue(Utils.canPlace(teppich, alle, grundriss)); // true
        assertTrue(Utils.canPlace(tisch, alle, grundriss)); // true
        assertTrue(Utils.canPlace(fenster, alle, grundriss)); // true
        assertFalse(Utils.canPlace(tuer, alle, grundriss)); // geht nicht, da nicht auf einer Wand
    }
}
