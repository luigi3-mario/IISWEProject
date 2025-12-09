package edu.westga.cs3211.p1.viewmodel;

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

public class LoginViewModel extends ViewModel {

	private StringProperty usernameProperty;
	private StringProperty passwordProperty;
	private BooleanProperty failedLoginProperty;

	/**
	 * Instantiates a new login view model.
	 */
	public LoginViewModel() {
		this.usernameProperty = new SimpleStringProperty("");
		this.passwordProperty = new SimpleStringProperty("");
		this.failedLoginProperty = new SimpleBooleanProperty(false);
		super.setModel(new SessionManager());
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
	 * Gets the password property.
	 * @return the contents of the field
	 */
	public StringProperty passwordProperty() {
		return this.passwordProperty;
	}
	
	/**
	 * Gets the failed login property.
	 * @return the contents of the field. 
	 */
	public BooleanProperty failedLoginProperty() {
		return this.failedLoginProperty;
	}
	
	/**
	 * Checks login credentials
	 */
	public void tryLogin() {
		this.failedLoginProperty.set(!super.getModel().tryLogin(this.usernameProperty.get(), this.passwordProperty.get()));
	}
}
