package edu.westga.cs3211.p1.model.login;

import java.io.FileNotFoundException;
import java.util.Map;
/**
 * Checks login info
 * @author Cade Allred
 * @version 15 Nov 2025
 */
public class LoginModel {
	private Map<String, String> userNamesAndPasswords;

	public Map<String, String> getUserNamesAndPasswords() {
		return userNamesAndPasswords;
	}
	public LoginModel() {
		try {
			TextDecoder decoder = new TextDecoder("model/UserNamesAndPasswords.txt");
			this.userNamesAndPasswords = decoder.getStringMap();
		}
		catch(FileNotFoundException exception) {
			System.err.print(exception.getMessage() + "\n");
		}
	}
	
	public Boolean CheckLogin(String username, String password) {
		try {
			return this.userNamesAndPasswords.get(username).equals(password);
		}
		catch(Exception exception) {
			System.err.print(exception.getMessage());
			return false;
		}
	}
}
