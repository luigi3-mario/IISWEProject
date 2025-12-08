package edu.westga.cs3211.p1.viewmodel;

import java.util.List;

import edu.westga.cs3211.p1.model.Inventory.Compartment;
import edu.westga.cs3211.p1.model.Inventory.Inventory;
import edu.westga.cs3211.p1.model.Inventory.StockItem;
import edu.westga.cs3211.p1.model.security.SessionManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class AddStockViewModel extends ViewModel{
private StringProperty userNameProperty;
	
	/**
	 * Constructor for the LandingPageViewModel
	 */
	public AddStockViewModel() {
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
	
	public List<Compartment> availableCompartments(StockItem toAdd) {
		Inventory currInventory = this.getModel().getInventory();
		return currInventory.availableCompartments(toAdd);
	}
	
	public void addItem(StockItem toAdd, Compartment chosenComp) {
		chosenComp.addItem(toAdd);
	}
}
