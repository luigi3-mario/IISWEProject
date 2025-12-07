package edu.westga.cs3211.p1.viewmodel;

import edu.westga.cs3211.p1.model.security.SessionManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * ViewModel for the Landing Page
 * @version 7 Dec 2025
 * @author Cade Allred
 */
public class LandingPageViewModel extends ViewModel{
	
	private StringProperty userNameProperty;
	
	/**
	 * Constructor for the LandingPageViewModel
	 */
	public LandingPageViewModel() {
		this.userNameProperty = new SimpleStringProperty("");
	}
	
	@Override
	public void setModel(SessionManager model) {
		super.setModel(model);
		this.userNameProperty.set(model.getSignedInCrewMate().getName());
	}
	
	public StringProperty userNameProperty() {
		return this.userNameProperty;
	}

}
