package edu.westga.cs3211.p1.viewmodel.Commands;

import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleEntry;

import edu.westga.cs3211.p1.model.Crew.CrewMateRole;
import edu.westga.cs3211.p1.model.credentialCheck.CheckCredentials;
import edu.westga.cs3211.p1.model.Crew.CrewMate;

public class Command extends SimpleEntry<String, Method> {
	private static final long serialVersionUID = 7747806204851962579L;
	private String description;
	
	
	public Command(String key, String description, Method method, CheckCredentials action) {
		super(key, method); 
		this.description = description;
	}
	
	public static void addToInventory() {
		
	}
	
	public static void seeChanges() {
		
	}
}
