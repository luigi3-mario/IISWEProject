package edu.westga.cs3211.p1.view;

import edu.westga.cs3211.p1.model.security.SessionManager;
import edu.westga.cs3211.p1.viewmodel.LoginViewModel;
import edu.westga.cs3211.p1.viewmodel.ViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * The codebehind class tied to the login page.
 * 
 * @author CS 3211
 * @version Fall 2025
 */
public class LoginCodeBehind extends CodeBehind {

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
	 * Instantiates a new login codebehind.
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
		this.submitButton.disableProperty().bindBidirectional(this.viewModel.loginButtonDisabledProperty());
	}
	
	@FXML
	void loginButtonClick() {
		this.viewModel.tryLogin();
		if (!this.viewModel.failedLoginProperty().get()) {
			this.SwitchScenes((Stage) this.submitButton.getScene().getWindow(), ViewConstants.LANDING_FXML);
		}
	}

	@Override
	/**
	 * sets the ViewModel's model
	 */
	public void setModel(SessionManager model) {
		this.viewModel.setModel(model);
	}

	@Override
	/**
	 * gets the ViewModel
	 * @return the ViewModel
	 */
	public ViewModel getViewModel() {
		return this.viewModel;
	}
}
