package edu.westga.cs3211.p1.view;

import java.io.IOException;
import java.net.URL;

import edu.westga.cs3211.p1.Main;
import edu.westga.cs3211.p1.viewmodel.LoginViewModel;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;

import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * The Class CodeBehind.
 * 
 * @author CS 3211
 * @version Fall 2025
 */
public class InventoriousController {

	@FXML
	private TextField inputTextField;
	
	@FXML
	private Button submitButton;

	private LoginViewModel viewModel;

	/**
	 * Instantiates a new greeting code behind.
	 * 
	 * @precondition none
	 * @precondition none
	 */
	public InventoriousController() {
		this.viewModel = new LoginViewModel();
	}

	@FXML
	void initialize() {

		this.bindComponentsToViewModel();
	}

	private void bindComponentsToViewModel() {
		this.inputTextField.textProperty().bindBidirectional(this.viewModel.textFieldProperty());
	}
	
	@FXML
	void loginButtonClick() throws IOException { 
		//TODO:temporarily skips validation and just loads the landing page
		Stage stage = (Stage) this.submitButton.getScene().getWindow();
		this.changeScenes(stage, ViewConstants.LANDING_FXML);
	}
	
	private void changeScenes(Stage stage, String location) throws IOException {
		Parent root;
		root = FXMLLoader.load(getClass().getResource(location));
		Scene scene = new Scene(root);
		stage.setScene(scene);
	}
}
