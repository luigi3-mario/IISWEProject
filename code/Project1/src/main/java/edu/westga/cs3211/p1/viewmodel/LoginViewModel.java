package edu.westga.cs3211.p1.viewmodel;

import java.io.StringReader;
import java.util.Scanner;

import edu.westga.cs3211.p1.model.security.SessionManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * The Class ViewModel.
 * 
 * @author CS 3211
 * @version Fall 2025
 */

public class LoginViewModel {

	private StringProperty textFieldProperty;
	private SessionManager loginModel;
	
	private String userName;
	private String password;
	
	private String input;
	private StringReader reader;
	private Scanner scanner;

	/**
	 * Instantiates a new login view model.
	 */
	public LoginViewModel() {
		this.textFieldProperty = new SimpleStringProperty("");
		this.loginModel = new SessionManager();
		//this.reader = new StringReader(this.input);
		//this.scanner = new Scanner(this.reader);
		//this.tryLogin();
	}

	/**
	 * Gets the textField property.
	 *
	 * @return the contents of the field
	 */
	public StringProperty textFieldProperty() {
		return this.textFieldProperty;
	}
	/**
	 * Checks login credentials when submit is clicked
	 */
	
	public void onSubmit() {
		this.input = this.textFieldProperty.getValue();
	}
	/**
	 * Checks login credentials
	 */
	
	public void tryLogin() {
		this.userName = this.scanner.nextLine();
		this.password = this.scanner.nextLine();
		this.loginModel.tryLogin(this.userName, this.password);
		}
}
