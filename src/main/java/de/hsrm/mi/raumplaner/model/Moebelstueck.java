package de.hsrm.mi.raumplaner.model;

import java.io.File;
import java.nio.file.Path;

public class Moebelstueck extends Rectangle{ //zuerst noch die schablone erstellen und dann davon erben

    private Position position;

    public Moebelstueck(String name, int stackability, int breite, int laenge, Path icon, Position position) {
        super(name, stackability, breite, laenge, icon);
        this.position = position;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
    

  

}
