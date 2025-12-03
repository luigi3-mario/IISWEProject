package edu.westga.cs3211.p1;

import java.io.IOException;

import edu.westga.cs3211.p1.view.ViewConstants;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;

/**
 * Main Application class.
 * @author CS 3211
 * @version Fall 2025
 */
public class Main extends Application {
	
	private Scene scene;
	private Stage primaryStage;

	@Override
	public void start(Stage primaryStage) {
		this.primaryStage = primaryStage;
		this.setScene(ViewConstants.LOGIN_FXML);
	}

	private void setScene(String layoutLocation) {
		try {
			Pane root = this.loadGui(layoutLocation);
			this.scene = new Scene(root);

			this.primaryStage.setScene(this.scene);
			this.primaryStage.setTitle(ViewConstants.WINDOW_TITLE);
			this.primaryStage.show();
		} catch (Exception exc) {
			exc.printStackTrace();
		}
	}

	private Pane loadGui(String fxmlLocation) throws IOException {
		FXMLLoader loader = new FXMLLoader();
		loader.setLocation(getClass().getResource(fxmlLocation));
		
		return (Pane) loader.load();
	}

	/**
	 * Entry point for the application
	 * 
	 * @param args not used
	 */
	public static void main(String[] args) {
		launch(args);
	}
}
