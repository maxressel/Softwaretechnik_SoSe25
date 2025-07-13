package de.hsrm.mi.raumplaner.ui.MoebelMenuUI;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelSchabloneUI.MoebelSchabloneView;
import de.hsrm.mi.raumplaner.ui.RaumplanerUI.RaumplanerViewController;

public class MoebelMenuController {
    private MoebelMenuView moebelMenuView;
    private final Position DEFAULTPOSITION;
    private final RaumplanerViewController rvc;

    public MoebelMenuController(RaumplanerViewController rvc) {
        moebelMenuView = new MoebelMenuView();
        this.rvc = rvc;
        DEFAULTPOSITION = new Position(0, 0);

        //Actions für SchabloneButtons in moebelMenuView
        moebelMenuView.getTischSchablone().getSchabloneButton().setOnAction(e -> {
            Moebelstueck newMoebelstueck = handleSchabloneAction(moebelMenuView.getTischSchablone());
            rvc.addMoebelstueck(newMoebelstueck);
            
        });
    
        moebelMenuView.getStuhlSchablone().getSchabloneButton().setOnAction(e -> {
            Moebelstueck newMoebelstueck = handleSchabloneAction(moebelMenuView.getStuhlSchablone());
            rvc.addMoebelstueck(newMoebelstueck);

        });
    
        moebelMenuView.getBettSchablone().getSchabloneButton().setOnAction(e -> {
            Moebelstueck newMoebelstueck = handleSchabloneAction(moebelMenuView.getBettSchablone());
            rvc.addMoebelstueck(newMoebelstueck);

        });
    }

    public MoebelMenuView getMoebelMenuView() {
        return moebelMenuView;
    }

    public void setMoebelMenuView(MoebelMenuView moebelMenuView) {
        this.moebelMenuView = moebelMenuView;
    }

    public Moebelstueck handleSchabloneAction(MoebelSchabloneView schabloneView) {
        return new Moebelstueck(schabloneView.getSchabloneName(), schabloneView.getStackability(), schabloneView.getSchabloneBreite(), schabloneView.getSchabloneLaenge(), null, DEFAULTPOSITION);
    }

}
