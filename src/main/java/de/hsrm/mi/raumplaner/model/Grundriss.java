package de.hsrm.mi.raumplaner.model;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;

import javafx.scene.paint.Paint;

public class Grundriss extends Rectangle {

    private static Grundriss instance = null;

    protected Collection<Rectangle> children;

    public Grundriss() {
        super();
        children = new ArrayList<>();
    }

    public Grundriss(String name, int laenge, int breite) {
        super(name, 0, breite, laenge, Path.of("grundriss.png"), Paint.valueOf("#AAAABB"));
        children = new ArrayList<>();
    }

    public static Grundriss getInstance() {
        if (instance == null) {
            instance = new Grundriss("Grundriss", 480, 640);
        }
        return instance;
    }

    public Collection<Rectangle> getChildren() {
        return children;
    }

    public void setChildren(Collection<Rectangle> children) {
        this.children = children;
    }

    @Override
    public Rectangle copy() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
