package de.hsrm.mi.raumplaner.model;

import java.nio.file.Path;

import javafx.scene.paint.Paint;

public class Moebelstueck extends Rectangle implements PositionableRectangle {
    private Position position;

    public Moebelstueck() {
        super();
        this.position = new Position(0, 0);
    }

    public Moebelstueck(String name, int stackability, int breite, int laenge, Path icon, Position position,
            Paint paint) {
        super(name, stackability, breite, laenge, icon, paint);
        this.position = position;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
    public Rectangle copy() {
        return new Moebelstueck(name, stackability, breite, laenge, icon, position, paint);
    }

}
