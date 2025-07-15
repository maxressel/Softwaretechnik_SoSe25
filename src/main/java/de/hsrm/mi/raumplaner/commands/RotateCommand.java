package de.hsrm.mi.raumplaner.commands;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;

public class RotateCommand implements Command {

    private final RectangleView rectangleView;
    private final double oldAngle;
    private final double newAngle;

    public RotateCommand(RectangleView rectangleView, double oldAngle, double newAngle) {
        this.rectangleView = rectangleView;
        this.oldAngle = oldAngle;
        this.newAngle = newAngle;
    }

    @Override
    public void execute() {
          if (rectangleView.getRectangle() instanceof Moebelstueck) {
            Moebelstueck m = (Moebelstueck) rectangleView.getRectangle();
            m.setWinkel(newAngle);
            rectangleView.updateFromModel();
        }
        
    }

    @Override
    public void undo() {
          if (rectangleView.getRectangle() instanceof Moebelstueck) {
            Moebelstueck m = (Moebelstueck) rectangleView.getRectangle();
            m.setWinkel(oldAngle);
            rectangleView.updateFromModel();
        }
        
    }
}
