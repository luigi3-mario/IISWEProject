package edu.westga.cs3211.p1.view;

import edu.westga.cs3211.p1.model.security.SessionManager;
import edu.westga.cs3211.p1.viewmodel.AddStockViewModel;
import edu.westga.cs3211.p1.viewmodel.LandingPageViewModel;
import edu.westga.cs3211.p1.viewmodel.ViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddStockCodeBehind extends CodeBehind{
	@FXML
	private Button returnToLanding;
	
	@FXML
	private Label currentCrewMateLabel;
	
	@FXML
	private TextField stockName;
	
	@FXML
	private TextField stockAmount;
	
	@FXML
	private CheckBox isPerishable;
	
	@FXML
	private CheckBox isFlammable;
	
	@FXML
	private CheckBox isLiquid;
	
	@FXML
	private DatePicker expirationDate;
	
	@FXML
	private ListView validCompartments;
	
	private AddStockViewModel viewModel;
	
	public AddStockCodeBehind() {
		this.viewModel = new AddStockViewModel();
	}
	

	/**
	 * sets the ViewModel's model
	 * @param model: the model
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
	void returnToLanding() {
		this.SwitchScenes((Stage) this.returnToLanding.getScene().getWindow(), ViewConstants.LANDING_FXML);
	}
	
	@FXML
	void findCompartments() {
		
	}
	
	@FXML void addStock() {
		
	}
}
