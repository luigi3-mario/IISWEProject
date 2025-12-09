package edu.westga.cs3211.p1.view;

import java.util.Date;

import edu.westga.cs3211.p1.model.Crew.CrewMate;
import edu.westga.cs3211.p1.model.Inventory.Transaction;
import edu.westga.cs3211.p1.model.security.SessionManager;
import edu.westga.cs3211.p1.viewmodel.ShipLogViewModel;
import edu.westga.cs3211.p1.viewmodel.ViewModel;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class ShipLogCodeBehind extends CodeBehind{
	
	private ShipLogViewModel viewModel;
	
	@FXML
	ListView<Transaction> transactions;
	
	@FXML
	DatePicker startDate, endDate;
	
	@FXML
	CheckBox showFlammable, showNonFlammable, showLiquid, showNonLiquid;
	
	@FXML
	Label invalidDateLabel;
	
	@FXML
	Button filterButton;
	
	@FXML
	void initialize() {
		this.bindComponentsToViewModel();
	}
	
	private void bindComponentsToViewModel() {
		this.transactions.itemsProperty().bindBidirectional(this.viewModel.filteredTransactionsProperty());
		
	}
	
	/**
	 * Constructor for ShipLogCodeBehind
	 */
	
	public ShipLogCodeBehind() {
		this.viewModel = new ShipLogViewModel();
	}
	
	@FXML
	void filterButtonClick() {
		this.viewModel.setStartDate(this.startDate.getValue());
		this.viewModel.setEndDate(this.endDate.getValue());
		this.viewModel.FilterTransactions();
	}

	@Override
	public void setModel(SessionManager model) {
		this.viewModel.setModel(model);
		
	}

	@Override
	public ViewModel getViewModel() {
		return this.viewModel;
	}
}
