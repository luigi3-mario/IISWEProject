package edu.westga.cs3211.p1.viewmodel;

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

	/**
	 * Instantiates a new login view model.
	 */
	public LoginViewModel() {
		this.userNameProperty = new SimpleStringProperty("");
	}

	/**
	 * Gets the name property.
	 *
	 * @return the nameProperty
	 */
	public StringProperty userNameProperty() {
		return this.userNameProperty;
	}
}
