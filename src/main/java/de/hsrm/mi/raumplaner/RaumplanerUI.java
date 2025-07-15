package de.hsrm.mi.raumplaner;

import de.hsrm.mi.raumplaner.model.Grundriss;
import de.hsrm.mi.raumplaner.ui.RaumplanerUI.RaumplanerViewController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RaumplanerUI extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        RaumplanerViewController raumplanerController = new RaumplanerViewController();
        raumplanerController.setStage(primaryStage);
        Scene raumplanerScene = new Scene(raumplanerController.getRaumplanerView());
        raumplanerScene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        primaryStage.setScene(raumplanerScene);
        primaryStage.setTitle("BITTE MEHR RAM DOWNLOADEN");
        primaryStage.show();
    }

}
