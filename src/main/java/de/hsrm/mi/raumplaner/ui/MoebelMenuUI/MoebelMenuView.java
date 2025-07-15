package de.hsrm.mi.raumplaner.ui.MoebelMenuUI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import de.hsrm.mi.raumplaner.model.Fenster;
import de.hsrm.mi.raumplaner.model.Moebelstueck;
import de.hsrm.mi.raumplaner.model.Position;
import de.hsrm.mi.raumplaner.model.Tuer;
import de.hsrm.mi.raumplaner.model.Wand;
import de.hsrm.mi.raumplaner.ui.MoebelMenuUI.MoebelSchabloneUI.SchabloneView;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;

public class MoebelMenuView extends VBox {
        private static final int TESTSTACKABILITY = 100;
        private final static Position DEFAULTPOSITION = new Position(0, 0);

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

                SchabloneView tischSchablone = new SchabloneView(
                                new Moebelstueck("Tisch", 1, 100, 200, null, DEFAULTPOSITION,
                                                Paint.valueOf("#ff5555")),
                                "Tisch");
                SchabloneView stuhlSchablone = new SchabloneView(
                                new Moebelstueck("Stuhl", 1, 50, 50, null, DEFAULTPOSITION,
                                                Paint.valueOf("#ff5555")),
                                "Stuhl");
                SchabloneView bettSchablone = new SchabloneView(
                                new Moebelstueck("Bett", 1, 140, 200, null, DEFAULTPOSITION, Paint.valueOf("#ff5555")),
                                "Bett");
                SchabloneView teppichSchablone = new SchabloneView(
                                new Moebelstueck("Teppich", 0, 500, 200, null, DEFAULTPOSITION,
                                                Paint.valueOf("#c07faaff")),
                                "Teppich");
                SchabloneView horWandSchablone = new SchabloneView(
                                new Wand("Hor. Wand", 1, 15, 200, null, DEFAULTPOSITION,
                                                Paint.valueOf("#666688")),
                                "Hor. Wand");
                SchabloneView vertWandSchablone = new SchabloneView(
                                new Wand("Vert. Wand", 1, 200, 15, null, DEFAULTPOSITION,
                                                Paint.valueOf("#666688")),
                                "Vert. Wand");
                SchabloneView horTuerSchablone = new SchabloneView(
                                new Tuer("hor. Tür", 2, 100, 8, null, DEFAULTPOSITION, Paint.valueOf("#ff0000ff")), "hor. Tür");
                SchabloneView horFensterSchablone = new SchabloneView(
                                new Fenster("hor. Fenster", 1, 80, 8, null, DEFAULTPOSITION, Paint.valueOf("#ff0000ff")),
                                "hor. Fenster");
                SchabloneView vertTuerSchablone = new SchabloneView(
                                new Tuer("vert. Tür", 2, 8, 100, null, DEFAULTPOSITION, Paint.valueOf("#ff0000ff")), "vert. Tür");
                SchabloneView vertFensterSchablone = new SchabloneView(
                                new Fenster("vert. Fenster", 1, 8, 80, null, DEFAULTPOSITION, Paint.valueOf("#ff0000ff")),
                                "vert. Fenster");
                schablonen.addAll(
                                Arrays.asList(
                                                tischSchablone,
                                                stuhlSchablone,
                                                bettSchablone,
                                                teppichSchablone,
                                                horTuerSchablone,
                                                horFensterSchablone,
                                                vertTuerSchablone,
                                                vertFensterSchablone,
                                                horWandSchablone,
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
