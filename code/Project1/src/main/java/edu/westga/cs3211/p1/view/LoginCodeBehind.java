package edu.westga.cs3211.p1.view;

import edu.westga.cs3211.p1.viewmodel.LoginViewModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * The Class CodeBehind.
 * 
 * @author CS 3211
 * @version Fall 2025
 */
public class LoginCodeBehind {

	@FXML
	private TextField userNameTextField;
	
	@FXML
	private TextField passwordTextField;

	@FXML
	private Button loginButton;

	@FXML
	private Label userNameLabel;
	
	@FXML
	private Label passwordLabel;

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
		this.userNameTextField.textProperty().bindBidirectional(this.viewModel.userNameProperty());
		this.passwordTextField.textProperty().bindBidirectional(this.viewModel.userNameProperty());
	}
	
	@FXML
	void handleLogin() {
		this.viewModel.tryLogin();
	}

}
