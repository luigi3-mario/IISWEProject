package edu.westga.cs3211.p1.view;

import java.util.List;

import edu.westga.cs3211.p1.model.Inventory.Compartment;
import edu.westga.cs3211.p1.model.Inventory.StockItem;
import edu.westga.cs3211.p1.model.security.SessionManager;
import edu.westga.cs3211.p1.viewmodel.AddStockViewModel;
import edu.westga.cs3211.p1.viewmodel.ViewModel;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * The codebehind class tied to the add stock page.
 * 
 * @author Connor Baesman
 * @version 8 Dec 2025
 */
public class AddStockCodeBehind extends CodeBehind {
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
	private Label warningDialogue;
	
	@FXML
	private ListView<Compartment> validCompartments;
	
	private AddStockViewModel viewModel;
	
	private StockItem pendingStock;
	
	/**
	 * Instantiates a new add stock codebehind.
	 * 
	 * @precondition none
	 * @precondition none
	 */
	public AddStockCodeBehind() {
		this.viewModel = new AddStockViewModel();
	}
	
	@FXML
	void initialize() {
		this.bindComponentsToViewModel();
	}
	
	private void bindComponentsToViewModel() {
		this.currentCrewMateLabel.textProperty().bindBidirectional(this.viewModel.userNameProperty());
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
	
	/**
	 * Switches the scene back to the Landing Page.
	 */
	@FXML
	void returnToLanding() {
		this.SwitchScenes((Stage) this.returnToLanding.getScene().getWindow(), ViewConstants.LANDING_FXML);
	}
	
	/**
	 * Sorts through the current inventory to find compartments that can store the input stock item, then displays the compartments.
	 * If stock could not be generated correctly, system indicates what field needs to change.
	 * If no compartments exist that can store the item, the system will say such.
	 */
	@FXML
	void findCompartments() {
		if (!this.generateValidStockToAdd()) {
			return;
		}
		List<Compartment> availableCompartments = this.viewModel.availableCompartments(this.pendingStock);
		this.validCompartments.setItems(FXCollections.observableList(availableCompartments));
		if (availableCompartments.isEmpty()) {
			this.warningDialogue.setText("Could not find compartment to store stock- please provide different stock data.");
		}
	}
	
	/**
	 * Adds the given stock to the selected compartment in the list.
	 * If no compartment is chosen, or no stock has been successfully created yet, does nothing.
	 */
	@FXML void addStock() {
		Compartment selectedCompartment = this.validCompartments.getSelectionModel().getSelectedItem();
		if (this.pendingStock != null || selectedCompartment != null) {
			this.viewModel.addItem(this.pendingStock, selectedCompartment);
			this.resetFields();
		} else {
			return;
		}
	}
	
	private boolean generateValidStockToAdd() {
		if (this.stockName.getText().isEmpty()) {
			this.warningDialogue.setText("Please provide a stock name.");
			return false;
		}
		if (this.stockAmount.getText().isEmpty()) {
			this.warningDialogue.setText("Please provide a stock amount.");
			return false;
		}
		if (this.isPerishable.isSelected() && this.expirationDate.getValue() == null) {
			this.warningDialogue.setText("Please provide expiration date for perishable stock.");
			return false;
		}
		this.pendingStock = new StockItem(this.stockName.getText(), Integer.parseInt(this.stockAmount.getText()), 
				this.isPerishable.isSelected(), this.isFlammable.isSelected(), this.isLiquid.isSelected());
		if (this.expirationDate.getValue() != null) {
			this.pendingStock.setExpirationDate(this.expirationDate.getValue());
		}
		return true;
	}
	
	private void resetFields() {
		this.pendingStock = null;
		this.stockName.setText("");
		this.stockAmount.setText("");
		this.isPerishable.setSelected(false);
		this.isFlammable.setSelected(false);
		this.isLiquid.setSelected(false);
		this.validCompartments.setItems(null);
		this.expirationDate.setValue(null);
	}
}
