package de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelSchabloneUI;

public class MoebelSchabloneController {

    private String name;
    private MoebelSchabloneView schabloneView;

    public MoebelSchabloneController(String name, int breite, int hoehe, int stackability){
        this.name = name;
        this.schabloneView = new MoebelSchabloneView("name", breite, hoehe, stackability);
    }

    public MoebelSchabloneView getMoebelSchabloneView(){
        return schabloneView;
    } 
    
}
