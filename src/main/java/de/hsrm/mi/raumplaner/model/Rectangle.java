package de.hsrm.mi.raumplaner.model;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Basisklasse für Grundriss, Möbelstücke und Möbelstückschablonen
 */

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Grundriss.class, name = "grundriss"),
        @JsonSubTypes.Type(value = Moebelstueck.class, name = "moebelstueck")
})
public class Rectangle {
    protected String name;
    protected int stackability;
    protected int breite;
    protected int laenge;
    protected double winkel;
    protected Path icon;
    protected Collection<Rectangle> children;

    public Rectangle() {
        children = new ArrayList<>();
    }

    public Rectangle(String name, int stackability, int breite, int laenge, Path icon) {
        this.name = name;
        this.stackability = stackability;
        this.breite = breite;
        this.laenge = laenge;
        this.icon = icon;
        children = new ArrayList<>();
    }

    public String getIcon() {
        return icon != null ? icon.toString() : null;
    }

    public void setIcon(String icon) {
        this.icon = icon != null ? Path.of(icon) : null;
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

    public double getWinkel() {
        return winkel;
    }

    public void rotate(double delta) {
        this.winkel = (this.winkel + delta) % 360;
        if (this.winkel < 0) {
            this.winkel += 360;
        }
    }
}
