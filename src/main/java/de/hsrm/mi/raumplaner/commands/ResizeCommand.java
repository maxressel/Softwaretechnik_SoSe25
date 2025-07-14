package de.hsrm.mi.raumplaner.commands;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;

public class ResizeCommand implements Command {
    private final RectangleView rectangleView;
    private final int oldBreite, oldLaenge;
    private final int newBreite, newLaenge;

    public ResizeCommand(RectangleView rectangleView, int oldBreite, int oldLaenge, int newBreite, int newLaenge) {
        this.rectangleView = rectangleView;
        this.oldBreite = oldBreite;
        this.oldLaenge = oldLaenge;
        this.newBreite = newBreite;
        this.newLaenge = newLaenge;
    }

    @Override
    public void execute() {
         if (rectangleView.getRectangle() instanceof Moebelstueck) {
            Moebelstueck m = (Moebelstueck) rectangleView.getRectangle();
            m.setBreite(newBreite);
            m.setLaenge(newLaenge);
            rectangleView.updateFromModel();
        }
       
    }

    @Override
    public void undo() {
         if (rectangleView.getRectangle() instanceof Moebelstueck) {
            Moebelstueck m = (Moebelstueck) rectangleView.getRectangle();
            m.setBreite(oldBreite);
            m.setLaenge(oldLaenge);
            rectangleView.updateFromModel();
        }
    }

}
