package de.hsrm.mi.raumplaner.ui.MoebelMenuUI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelSchabloneUI.SchabloneView;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;

public class MoebelMenuView extends VBox {
    private static final int TESTSTACKABILITY = 100;

    private VBox moebelMenuHeader;
    private Label moebelMenuLabel;

    private List<SchabloneView> schablonen;

    public MoebelMenuView() {
        schablonen = new ArrayList<>();

        moebelMenuHeader = new VBox();
        moebelMenuLabel = new Label("Möbel Menü");
        moebelMenuHeader.getChildren().add(moebelMenuLabel);
        moebelMenuHeader.getStyleClass().add("moebel-menu-header");
        moebelMenuHeader.setAlignment(Pos.CENTER);

        GridPane moebelMenuGrid = new GridPane();
        moebelMenuGrid.setHgap(10);
        moebelMenuGrid.setVgap(10);

        SchabloneView tischSchablone = new SchabloneView("Tisch", 200, 100, TESTSTACKABILITY, Paint.valueOf("#ff5555"));
        SchabloneView stuhlSchablone = new SchabloneView("Stuhl", 50, 50, TESTSTACKABILITY, Paint.valueOf("#ff5555"));
        SchabloneView bettSchablone = new SchabloneView("Bett", 200, 100, TESTSTACKABILITY, Paint.valueOf("#ff5555"));
        SchabloneView teppichSchablone = new SchabloneView("Teppich", 500, 200, 0, Paint.valueOf("#c07faaff"));
        SchabloneView horWandSchablone = new SchabloneView("Hor. Wand", 20, 200, TESTSTACKABILITY,
                Paint.valueOf("#666688"));
        SchabloneView vertWandSchablone = new SchabloneView("Vert. Wand", 200, 20, TESTSTACKABILITY,
                Paint.valueOf("#666688"));
        schablonen.addAll(
                Arrays.asList(tischSchablone, stuhlSchablone, bettSchablone, teppichSchablone, horWandSchablone,
                        vertWandSchablone));

        VBox.setVgrow(moebelMenuGrid, Priority.ALWAYS);

        schablonen.forEach(s -> {
            int index = schablonen.indexOf(s);
            moebelMenuGrid.add(s, index % 2, (index / 2));
        });

        this.getChildren().addAll(moebelMenuHeader, moebelMenuGrid);
        this.getStyleClass().add("moebel-menu-view");
        this.setSpacing(20);
    }

    public List<SchabloneView> getSchablonen() {
        return schablonen;
    }

}
