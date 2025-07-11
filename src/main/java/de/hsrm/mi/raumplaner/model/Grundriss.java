package de.hsrm.mi.raumplaner.model;

import java.nio.file.Path;
import java.util.ArrayList;

public class Grundriss extends Rectangle {

    private static Grundriss instance = null;

    public Grundriss() {
        super();
        this.setChildren(new ArrayList<>());
    }

    public Grundriss(String name, int laenge, int breite) {
        super(name, 0, breite, laenge, Path.of("grundriss.png"));
    }

    public static Grundriss getInstance() {
        if (instance == null) {
            instance = new Grundriss("Grundriss", 480, 640);
        }
        return instance;
    }
}
