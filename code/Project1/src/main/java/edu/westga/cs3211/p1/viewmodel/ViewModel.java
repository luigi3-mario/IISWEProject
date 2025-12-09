package edu.westga.cs3211.p1.viewmodel;

import edu.westga.cs3211.p1.model.security.SessionManager;

/** Abstract class that viewmodels inherit from.
 * Primarily stores the status of the current session.
 * @author Cade Allred
 * @version 7 Dec 2025
 */
public abstract class ViewModel {
	
	private SessionManager model;
	
	/**
	 * sets the model
	 * @param model the model
	 */
	public void setModel(SessionManager model) {
		this.model = model;
	}
	
	/**
	 * gets the model
	 * @return the model
	 */
	public SessionManager getModel() {
		return this.model;
	}

}
