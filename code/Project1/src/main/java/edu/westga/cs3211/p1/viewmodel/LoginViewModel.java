package edu.westga.cs3211.p1.viewmodel;

import java.io.StringReader;

import edu.westga.cs3211.p1.model.security.SessionManager;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * The Class ViewModel.
 * 
 * @author CS 3211
 * @version Fall 2025
 */

public class LoginViewModel {

	private StringProperty usernameProperty;
	private StringProperty passwordProperty;
	private BooleanProperty failedLoginProperty;
	private SessionManager loginModel;
	
	private String userName;
	private String password;
	
	private String input;
	private StringReader reader;

	/**
	 * Instantiates a new login view model.
	 */
	public LoginViewModel() {
		this.usernameProperty = new SimpleStringProperty("");
		this.passwordProperty = new SimpleStringProperty("");
		this.failedLoginProperty = new SimpleBooleanProperty(false);
		this.loginModel = new SessionManager();
	}

	/**
	 * Gets the textField property.
	 *
	 * @return the contents of the field
	 */
	public StringProperty textFieldProperty() {
		return this.usernameProperty;
	}
	
	/**
	 * gets the password property
	 * @return the contents of the field
	 */
	public StringProperty passwordProperty() {
		return this.passwordProperty;
	}
	
	public BooleanProperty failedLoginProperty() {
		return this.failedLoginProperty;
	}
	
	/**
	 * Checks login credentials
	 */
	public void TryLogin() {
		this.failedLoginProperty.set(!this.loginModel.tryLogin(this.usernameProperty.get(), this.passwordProperty.get()));
	}
}
