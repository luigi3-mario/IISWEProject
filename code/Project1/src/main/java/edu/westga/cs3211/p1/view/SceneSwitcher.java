package edu.westga.cs3211.p1.view;

import java.io.IOException;
import java.net.URL;

import edu.westga.cs3211.p1.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneSwitcher {
	
	/**
	 * Switches the stage's scene to the scene stored in FXML at newScene
	 * @param stage: the stage
	 * @param newScene: the FXML file of the new scene
	 */
	public static void SwitchScenes(Stage stage, String newScene) {
		URL newSceneLocation = Main.class.getResource(newScene);
		try {
			Parent root = FXMLLoader.load(newSceneLocation);
			Scene scene = new Scene(root);
			stage.setScene(scene);
		}
		catch(IOException exception) {
			exception.printStackTrace();
		}
	}
}
