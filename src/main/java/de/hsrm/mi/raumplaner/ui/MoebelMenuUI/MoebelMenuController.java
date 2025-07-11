package de.hsrm.mi.raumplaner.ui.MoebelMenuUI;

import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;

public class MoebelMenuController {
    private MoebelMenuView moebelMenuView;
    private Position defaultPosition;

    public MoebelMenuController() {
        moebelMenuView = new MoebelMenuView();
        defaultPosition = new Position(0, 0);
    }

    public MoebelMenuView getMoebelMenuView() {
        return moebelMenuView;
    }

    public void setMoebelMenuView(MoebelMenuView moebelMenuView) {
        this.moebelMenuView = moebelMenuView;
    }

    public void initialize(){
        moebelMenuView.getTischSchablone().getSchabloneButton().setOnAction(e -> {
            String schabloneName = moebelMenuView.getTischSchablone().getSchabloneName();
            int schabloneBreite = moebelMenuView.getTischSchablone().getSchabloneBreite();
            int schabloneLaenge = moebelMenuView.getTischSchablone().getSchabloneLaenge();
            int schabloneStackability = moebelMenuView.getTischSchablone().getStackability();
            Moebelstueck moebelstueck = new Moebelstueck(schabloneName, schabloneStackability, schabloneBreite, schabloneLaenge, null, defaultPosition);
        });
    }
}
