package de.hsrm.mi.raumplaner.commands;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;

public class MoveCommand implements Command{
    private final Moebelstueck moebel;
    private final double oldX, oldY;
    private final double newX, newY;

    public MoveCommand(Moebelstueck moebel, double oldX, double oldY, double newX, double newY) {
        this.moebel = moebel;
        this.oldX = oldX;
        this.oldY = oldY;
        this.newX = newX;
        this.newY = newY;
    }

    @Override
    public void execute() {
        moebel.setPosition(new Position((int) newX, (int) newY));
    }

    @Override
    public void undo() {
        moebel.setPosition(new Position((int) oldX, (int) oldY));
    }
}
