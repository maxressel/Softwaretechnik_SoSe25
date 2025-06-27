package de.hsrm.mi.raumplaner.model;

import java.io.File;

public class Moebelstueck { //zuerst noch die schablone erstellen und dann davon erben

    private String name;
    private File icon;
    private int stackability;
    private int breite;
    private int laenge;
    private Position position;

    public Moebelstueck(String name, File icon, int stackability, int breite, int laenge,
            Position position) {
        this.name = name;
        this.icon = icon;
        this.stackability = stackability;
        this.breite = breite;
        this.laenge = laenge;
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public File getIcon() {
        return icon;
    }

    public void setIcon(File icon) {
        this.icon = icon;
    }

    public int getStackability() {
        return stackability;
    }

    public void setStackability(int stackability) {
        this.stackability = stackability;
    }

    public int getBreite() {
        return breite;
    }

    public void setBreite(int breite) {
        this.breite = breite;
    }

    public int getLaenge() {
        return laenge;
    }

    public void setLaenge(int laenge) {
        this.laenge = laenge;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

}
