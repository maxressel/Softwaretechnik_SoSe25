package de.hsrm.mi.raumplaner.ui.MoebelMenuUI;

public class MoebelMenuController {
    private MoebelMenuView moebelMenuView;

    public MoebelMenuController() {
        moebelMenuView = new MoebelMenuView();
    }

    public MoebelMenuView getMoebelMenuView() {
        return moebelMenuView;
    }

    public void setMoebelMenuView(MoebelMenuView moebelMenuView) {
        this.moebelMenuView = moebelMenuView;
    }

}
