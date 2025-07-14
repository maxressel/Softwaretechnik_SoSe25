package de.hsrm.mi.raumplaner;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.ui.RaumplanerUI.RaumplanerViewController;
import de.hsrm.mi.raumplaner.ui.StartUI.StartViewController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RaumplanerUI extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        RaumplanerViewController raumplanerController = new RaumplanerViewController();
        StartViewController startViewController = new StartViewController();
        Scene raumplanerScene = new Scene(raumplanerController.getRaumplanerView());
        Scene startScene = new Scene(startViewController.getStartView());
        raumplanerScene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        primaryStage.setScene(raumplanerScene);
        primaryStage.setTitle("BITTE MEHR RAM DOWNLOADEN");
        primaryStage.show();
    }

}
