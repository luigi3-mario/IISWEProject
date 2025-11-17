package edu.westga.cs3211.p1.model.Crew;

import edu.westga.cs3211.p1.viewmodel.Commands.Command;

public class CrewMate {
	private CrewMateRole role;
	private String name;
	private String password;
	
	public CrewMate(String name, String password, CrewMateRole role) {
		this.name = name;
		this.password = password;
		this.role = role;
	}
	
	public CrewMateRole getRole(){
		return this.role;
	}
	
	public String getName() {
		return this.name;
	}
	
	public Boolean checkPassword(String inputPassword) {
		return this.password.equals(inputPassword);
	}
}
