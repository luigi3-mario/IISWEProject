package edu.westga.cs3211.p1.viewmodel.Commands;

import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleEntry;

import edu.westga.cs3211.p1.model.security.CheckCredentials;

/**
 * A Command the user can invoke by typing its name
 * @version 17 Nov 2025
 * @author Cade Allred
 */
public class Command extends SimpleEntry<String, Method> {
	private static final long serialVersionUID = 7747806204851962579L;
	private String description;
	/**
	 * Constructor for the Command class
	 * @param key the word that will be typed to invoke the command
	 * @param description a description of what the command does
	 * @param method the method the command calls when invoked
	 * @param action the model-side reference for checking whether the user is allowed to perform this Command
	 */
	
	public Command(String key, String description, Method method, CheckCredentials action) {
		super(key, method); 
		this.description = description;
	}
	
	/**
	 * adds an item to the inventory
	 */
	public static void addToInventory() {
		
	}
	
	/**
	 * lets the user view changes to the inventory
	 */
	public static void seeChanges() {
		
	}
}
