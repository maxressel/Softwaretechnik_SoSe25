package de.hsrm.mi.raumplaner.model;

import java.nio.file.Path;

import javafx.scene.paint.Paint;

/**
* Schablone, die verwendet wird, um einfacher konkrete Möbel zu platzieren
 */
public class MoebelSchablone extends Rectangle {

    public MoebelSchablone(String name, int stackability, int breite, int laenge, Path icon, Paint paint) {
        super(name, stackability, breite, laenge, icon, paint);
    }

    @Override
    public Rectangle copy() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
