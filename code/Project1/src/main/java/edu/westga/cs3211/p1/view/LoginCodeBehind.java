package edu.westga.cs3211.p1.view;

import edu.westga.cs3211.p1.viewmodel.LoginViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import javafx.scene.control.TextField;

/**
 * The Class CodeBehind.
 * 
 * @author CS 3211
 * @version Fall 2025
 */
public class LoginCodeBehind {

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
	public LoginCodeBehind() {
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
	void submit() {
		this.viewModel.onSubmit();
	}
}
