package de.hsrm.mi.raumplaner.model;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;

/**
 * Basisklasse für Grundriss, Möbelstücke und Möbelstückschablonen
 */
public class Rectangle{
    protected String name;
    protected int stackability;
    protected int breite;
    protected int laenge;
    protected Path icon;
    protected Collection<Rectangle> children;

    public Rectangle(String name, int stackability, int breite, int laenge, Path icon) {
        this.name = name;
        this.stackability = stackability;
        this.breite = breite;
        this.laenge = laenge;
        this.icon = icon;
        children = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public Collection<Rectangle> getChildren() {
        return children;
    }

    public void setChildren(Collection<Rectangle> children) {
        this.children = children;
    }   
}
