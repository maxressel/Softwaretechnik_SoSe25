package de.hsrm.mi.raumplaner.ui.GrundrissUI;

public class GrundrissController {

    private GrundrissView grundrissView;

    public GrundrissController() {
        this.grundrissView = new GrundrissView();
    }

    public GrundrissView getGrundrissView() {
        return grundrissView;
    }

    public void setGrundrissView(GrundrissView grundrissView) {
        this.grundrissView = grundrissView;
    }

    
    
}
