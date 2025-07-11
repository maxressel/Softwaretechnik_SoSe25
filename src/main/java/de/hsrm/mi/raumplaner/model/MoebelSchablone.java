package de.hsrm.mi.raumplaner.model;

import java.nio.file.Path;

/**
* Schablone, die verwendet wird, um einfacher konkrete Möbel zu platzieren
 */
public class MoebelSchablone extends Rectangle {

    public MoebelSchablone(String name, int stackability, int breite, int laenge, Path icon) {
        super(name, stackability, breite, laenge, icon);
    }
}
