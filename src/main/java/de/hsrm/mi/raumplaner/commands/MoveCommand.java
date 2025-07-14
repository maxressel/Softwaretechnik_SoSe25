package de.hsrm.mi.raumplaner.commands;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;

public class MoveCommand implements Command{
    private final Moebelstueck moebelstueck;
    private final double oldX, oldY;
    private final double newX, newY;

    public MoveCommand(Moebelstueck moebelstueck, double oldX, double oldY, double newX, double newY) {
        this.moebelstueck = moebelstueck;
        this.oldX = oldX;
        this.oldY = oldY;
        this.newX = newX;
        this.newY = newY;
    }

    @Override
    public void execute() {
        moebelstueck.setPosition(new Position((int) newX, (int) newY));
    }

    @Override
    public void undo() {
        moebelstueck.setPosition(new Position((int) oldX, (int) oldY));
    }
}
