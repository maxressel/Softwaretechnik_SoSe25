package de.hsrm.mi.taschenrechner.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class TaschenrechnerUI extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		try {
			BorderPane border = new BorderPane();
			Scene scene = new Scene(border);

			// Nicht-Java-Dateien wie CSS, FXML etc fuer Gradle-Projekt 
			// in src/main/resources  (NICHT unter src/main/java)
			scene.getStylesheets().add(getClass().getResource("/application.css").toExternalForm());

			/* 
			 * HIER gerne Code ergänzen 
			 */




			primaryStage.setTitle("Der freundliche Taschenrechner");
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}
