package de.hsrm.mi.raumplaner.ui.GrundrissUI;

import de.hsrm.mi.raumplaner.model.Grundriss;

public class GrundrissController {

    private GrundrissView grundrissView;

    public GrundrissController() {
        this.grundrissView = new GrundrissView(Grundriss.getInstance());
    }

    public GrundrissView getGrundrissView() {
        return grundrissView;
    }

    public void setGrundrissView(GrundrissView grundrissView) {
        this.grundrissView = grundrissView;
    }
}
