package de.hsrm.mi.raumplaner.ui.MenuBarUI;

public class MenuBarController {
    
    private MenuBarView menubarView;

    public MenuBarController() {
        menubarView = new MenuBarView();
    }

    public MenuBarView getMenubarView() {
        return menubarView;
    }

    public void setMenubarView(MenuBarView menubarView) {
        this.menubarView = menubarView;
    }

}
