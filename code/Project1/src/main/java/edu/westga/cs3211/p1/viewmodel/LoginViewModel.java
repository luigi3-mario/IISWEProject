package edu.westga.cs3211.p1.viewmodel;

import edu.westga.cs3211.p1.model.login.LoginModel;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * The Class ViewModel.
 * 
 * @author CS 3211
 * @version Fall 2025
 */

public class LoginViewModel {

	private StringProperty userNameProperty;
	private StringProperty passwordProperty;
	private LoginModel loginModel;

	/**
	 * Instantiates a new login view model.
	 */
	public LoginViewModel() {
		this.userNameProperty = new SimpleStringProperty("");
		this.passwordProperty = new SimpleStringProperty("");
		this.loginModel = new LoginModel();
	}

	/**
	 * Gets the userName property.
	 *
	 * @return the nameProperty
	 */
	public StringProperty userNameProperty() {
		return this.userNameProperty;
	}
	
	/**
	 * Gets the password property
	 * 
	 * @return the password property
	 */
	public StringProperty passwordProperty() {
		return this.passwordProperty;
	}
	
	public void tryLogin() {
		if(this.loginModel.CheckLogin(this.userNameProperty.get(), this.passwordProperty.get())) {
			return; //TODO implement changing page
		}
		else {
			return; //TODO implement alert for incorrect password
		}
	}
}
