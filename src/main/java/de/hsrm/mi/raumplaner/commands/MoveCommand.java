package de.hsrm.mi.raumplaner.commands;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;

public class MoveCommand implements Command {
    private final RectangleView rectangleView;
    private final double oldX, oldY;
    private final double newX, newY;

    public MoveCommand(RectangleView rectangleView, double oldX, double oldY, double newX, double newY) {
        this.rectangleView = rectangleView;
        this.oldX = oldX;
        this.oldY = oldY;
        this.newX = newX;
        this.newY = newY;
    }

    @Override
    public void execute() {
        if (rectangleView.getRectangle() instanceof Moebelstueck) {
            Moebelstueck m = (Moebelstueck) rectangleView.getRectangle();
            m.setPosition(new Position((int) newX, (int) newY));
            rectangleView.updateFromModel();
        }
    }

    @Override
    public void undo() {
        if (rectangleView.getRectangle() instanceof Moebelstueck) {
            Moebelstueck m = (Moebelstueck) rectangleView.getRectangle();
            m.setPosition(new Position((int) oldX, (int) oldY));
            rectangleView.updateFromModel();
        }
    }
}
