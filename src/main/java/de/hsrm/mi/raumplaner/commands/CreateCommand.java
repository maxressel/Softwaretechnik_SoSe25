package de.hsrm.mi.raumplaner.commands;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.ui.GrundrissUI.GrundrissView;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;

public class CreateCommand implements Command{

    private final RectangleView rectangleView;
    private final GrundrissView grundrissView;

    public CreateCommand(RectangleView rectangleView, GrundrissView grundrissView) {
        this.rectangleView = rectangleView;
        this.grundrissView = grundrissView;
    }
    @Override
    public void execute() {
        grundrissView.getRectangles().add(rectangleView);
        grundrissView.refresh();
    }

    @Override
    public void undo() {
       grundrissView.getRectangles().remove(rectangleView);
       grundrissView.refresh();
    }

}
