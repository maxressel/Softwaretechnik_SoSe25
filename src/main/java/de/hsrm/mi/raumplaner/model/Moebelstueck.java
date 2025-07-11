package de.hsrm.mi.raumplaner.model;

import java.nio.file.Path;

public class Moebelstueck extends Rectangle{ 
    private Position position;

    
    public Moebelstueck() {
        super();
        this.position = new Position(0, 0);
    }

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
