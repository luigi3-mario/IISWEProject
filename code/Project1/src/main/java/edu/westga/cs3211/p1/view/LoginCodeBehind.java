package edu.westga.cs3211.p1.view;

import edu.westga.cs3211.p1.viewmodel.LoginViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * The Class CodeBehind.
 * 
 * @author CS 3211
 * @version Fall 2025
 */
public class LoginCodeBehind {

	@FXML
	private TextField usernameTextField;
	
	@FXML
	private PasswordField passwordField;
	
	@FXML
	private Button submitButton;
	
	@FXML
	private Label failedLoginLabel;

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
		this.usernameTextField.textProperty().bindBidirectional(this.viewModel.textFieldProperty());
		this.passwordField.textProperty().bindBidirectional(this.viewModel.passwordProperty());
		this.failedLoginLabel.visibleProperty().bind(this.viewModel.failedLoginProperty());
	}
	
	@FXML
	void loginButtonClick() {
		this.viewModel.TryLogin();
		if(!this.viewModel.failedLoginProperty().get()) {
			SceneSwitcher.SwitchScenesAndSendData((Stage)this.submitButton.getScene().getWindow(),
					ViewConstants.LANDING_FXML, this.viewModel.sessionManager());
		}
	}
}
