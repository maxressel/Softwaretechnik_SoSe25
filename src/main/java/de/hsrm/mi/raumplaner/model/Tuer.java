package de.hsrm.mi.raumplaner.model;

import java.nio.file.Path;

import javafx.scene.paint.Paint;

public class Tuer extends Rectangle implements PositionableRectangle {
    private Position position;

    public Tuer() {
        super();
        this.position = new Position(0, 0);
    }

    public Tuer(String name, int stackability, int breite, int laenge, Path icon, Position position,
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
        return new Tuer(name, stackability, breite, laenge, icon, position, paint);
    }
}
