package de.hsrm.mi.raumplaner.model;

import java.nio.file.Path;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import javafx.scene.paint.Paint;

/**
 * Basisklasse für Grundriss, Möbelstücke und Möbelstückschablonen
 */

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Grundriss.class, name = "grundriss"),
        @JsonSubTypes.Type(value = Moebelstueck.class, name = "moebelstueck")
})
public abstract class Rectangle {
    protected String name;
    protected int stackability;
    protected int breite;
    protected int laenge;
    protected double winkel;
    protected Path icon;
    @JsonIgnore
    protected Paint paint;

    public Rectangle() {
    }

    public Rectangle(String name, int stackability, int breite, int laenge, Path icon, Paint paint) {
        this.name = name;
        this.stackability = stackability;
        this.breite = breite;
        this.laenge = laenge;
        this.icon = icon;
        this.paint = paint;
    }

    public abstract Rectangle copy();

    @JsonProperty("paint")
    public String getFillAsString() {
        return paint == null ? null : paint.toString();
    }

    @JsonProperty("paint")
    public void setFillFromString(String colorStr) {
        this.paint = Paint.valueOf(colorStr);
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

    public double getWinkel() {
        return winkel;
    }

    public void setWinkel(double winkel) {
        this.winkel = winkel;
    }

    public Paint getPaint() {
        return paint;
    }

    public void setPaint(Paint paint) {
        this.paint = paint;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + stackability;
        result = prime * result + breite;
        result = prime * result + laenge;
        long temp;
        temp = Double.doubleToLongBits(winkel);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Rectangle other = (Rectangle) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (stackability != other.stackability)
            return false;
        if (breite != other.breite)
            return false;
        if (laenge != other.laenge)
            return false;
        if (Double.doubleToLongBits(winkel) != Double.doubleToLongBits(other.winkel))
            return false;
        return true;
    }

}
