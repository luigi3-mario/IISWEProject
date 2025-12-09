package edu.westga.cs3211.p1.viewmodel;

import edu.westga.cs3211.p1.model.security.CheckCredentials;
import edu.westga.cs3211.p1.model.security.SessionManager;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * ViewModel for the Landing Page
 * @version 7 Dec 2025
 * @author Cade Allred
 */
public class LandingPageViewModel extends ViewModel{
	
	private StringProperty userNameProperty;
	private BooleanProperty logButtonDisabled;
	
	/**
	 * Constructor for the LandingPageViewModel
	 */
	public LandingPageViewModel() {
		this.userNameProperty = new SimpleStringProperty("");
		this.logButtonDisabled = new SimpleBooleanProperty(true);
	}
	
	@Override
	public void setModel(SessionManager model) {
		super.setModel(model);
		this.userNameProperty.set(model.getSignedInCrewMate().getName());
		this.logButtonDisabled.set(!CheckCredentials.CREDENTIALS_FOR_REVIEW_LOG.check(this.getModel().getSignedInCrewMate()));
	}
	
	/**
	 * property to store the current CrewMate's username
	 * @return the userame
	 */
	public StringProperty userNameProperty() {
		return this.userNameProperty;
	}
<<<<<<< Updated upstream
=======
	
	/**
	 * property for whether the current crewmate can see the log
	 * @return whether the login button will be disabled
	 */
	public BooleanProperty logButtonDisabled() {
		return this.logButtonDisabled;
	}

>>>>>>> Stashed changes
}
