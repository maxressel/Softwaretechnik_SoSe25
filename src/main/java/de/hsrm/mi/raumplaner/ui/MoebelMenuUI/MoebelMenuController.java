package de.hsrm.mi.raumplaner.ui.MoebelMenuUI;

import de.hsrm.mi.raumplaner.model.Rectangle;
import de.hsrm.mi.raumplaner.ui.RaumplanerUI.RaumplanerViewController;

public class MoebelMenuController {
    private MoebelMenuView moebelMenuView;
    // private final static Position DEFAULTPOSITION = new Position(0, 0);
    private final RaumplanerViewController rvc;

    public MoebelMenuController(RaumplanerViewController rvc) {
        moebelMenuView = new MoebelMenuView();
        this.rvc = rvc;

        // Actions für SchabloneButtons in moebelMenuView
        moebelMenuView.getSchablonen().forEach(s -> {
            s.getSchabloneButton().setOnAction(click -> {
                Rectangle newMoebelstueck = s.getTemplate().copy();
                rvc.addMoebelstueck(newMoebelstueck, s.getTemplate().getPaint());
            });
        });
    }

    public MoebelMenuView getMoebelMenuView() {
        return moebelMenuView;
    }

    public void setMoebelMenuView(MoebelMenuView moebelMenuView) {
        this.moebelMenuView = moebelMenuView;
    }
}
