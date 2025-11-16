package edu.westga.cs3211.p1.model;

import java.util.HashMap;
import java.util.Map;
/**
 * Checks login info
 * @author Cade Allred
 * @version 15 Nov 2025
 */
public class LoginChecker {
	private Map<String, String> userNamesAndPasswords;
	
	public LoginChecker() {
		this.userNamesAndPasswords = new HashMap<String, String>();
	}
}
