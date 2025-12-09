package edu.westga.cs3211.p1.view;

import edu.westga.cs3211.p1.model.security.SessionManager;
import edu.westga.cs3211.p1.viewmodel.LandingPageViewModel;
import edu.westga.cs3211.p1.viewmodel.ViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/**
 * The codebehind class tied to the landing page.
 * 
 * @author Cade Allred 
 * @version 6 Dec 2025
 */
public class LandingPageCodeBehind extends CodeBehind {
	
	@FXML
	private Button addStockButton;
	
	@FXML
	private Button viewLogButton;
	
	@FXML
	private Label currentCrewMateLabel;
	
	private LandingPageViewModel viewModel;
	
	/**
	 * Instantiates a new landing codebehind.
	 * 
	 * @precondition none
	 * @precondition none
	 */
	public LandingPageCodeBehind() {
		this.viewModel = new LandingPageViewModel();
	}
	
	@FXML
	void initialize() {
		this.bindComponentsToViewModel();
	}
	
	private void bindComponentsToViewModel() {
		this.currentCrewMateLabel.textProperty().bindBidirectional(this.viewModel.userNameProperty());
		this.viewLogButton.disableProperty().bindBidirectional(this.viewModel.logButtonDisabled());
	}

	/**
	 * sets the ViewModel's model
	 * @param model the model
	 */
	@Override
	public void setModel(SessionManager model) {
		this.viewModel.setModel(model);
	}

	/**
	 * gets the viewModel
	 * @return the viewModel
	 */
	@Override
	public ViewModel getViewModel() {
		return this.viewModel;
	}
	
	@FXML
	void addStockSwitch() {
		this.SwitchScenes((Stage) this.addStockButton.getScene().getWindow(), ViewConstants.ADDSTOCK_FXML);
	}
	
	@FXML
	void viewLogSwitch() {
		this.SwitchScenes((Stage) this.viewLogButton.getScene().getWindow(), ViewConstants.SHIPLOG_FXML);
	}
}
