package de.hsrm.mi.raumplaner.model;

import java.io.File;
import java.nio.file.Path;

public class MoebelSchablone extends Rectangle {

    public MoebelSchablone(String name, int stackability, int breite, int laenge, Path icon) {
        super(name, stackability, breite, laenge, icon);
    }
}
