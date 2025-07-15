package de.hsrm.mi.raumplaner.commands;

import de.hsrm.mi.raumplaner.ui.RaumplanerUI.RaumplanerViewController;
import de.hsrm.mi.raumplaner.ui.RectangleUI.RectangleView;

public class CreateCommand implements Command {

    private final RectangleView rectangleView;
    private final RaumplanerViewController rvc;

    public CreateCommand(RectangleView rectangleView, RaumplanerViewController rvc) {
        this.rectangleView = rectangleView;
        this.rvc = rvc;
    }

    @Override
    public void execute() {
        rvc.addMoebelstueck(rectangleView.getRectangle(), rectangleView.getRectangle().getPaint());
        // grundrissView.refresh();
    }

    @Override
    public void undo() {
        // TODO
        // grundrissView.getRectangles().remove(rectangleView);
        // grundrissView.refresh();
    }

}
