package edu.westga.cs3211.p1.view;

import java.io.IOException;
import java.net.URL;

import edu.westga.cs3211.p1.Main;
import edu.westga.cs3211.p1.model.security.SessionManager;
import edu.westga.cs3211.p1.viewmodel.ViewModel;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * @author Cade Allred
 * @version 7 Dec 2025
 * basic class that all codebehinds will inherit from.
 * Facilitates passing the model data to a new scene.
 */

public abstract class CodeBehind {
	
	/**
	 * takes in a model and sends it to the ViewModel.
	 */
	public abstract void setModel(SessionManager model);
	
	/**
	 * gets the viewModel
	 * @return the viewModel
	 */
	public abstract ViewModel getViewModel();
	
	/**
	 * Switches the stage's scene to the scene stored in FXML at newScene
	 * @param stage: the stage
	 * @param newScene: the FXML file of the new scene
	 */
	public void SwitchScenes(Stage stage, String newScene) {
		URL newSceneLocation = Main.class.getResource(newScene);
		try {
			FXMLLoader loader = new FXMLLoader(newSceneLocation);
			Parent root = loader.load();
			CodeBehind newController = loader.getController();
			newController.setModel(this.getViewModel().getModel());
			Scene scene = new Scene(root);
			stage.setScene(scene);
		}
		catch(IOException exception) {
			exception.printStackTrace();
		}
	}
}
