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
	 * Constructor for the AddStockViewModel
	 */
	public AddStockViewModel() {
		this.userNameProperty = new SimpleStringProperty("");
	}
	
	@Override
	public void setModel(SessionManager model) {
		super.setModel(model);
		this.userNameProperty.set(model.getSignedInCrewMate().getName());
	}
	
	/**
	 * Gets the session username.
	 * @return Logged in username
	 */
	public StringProperty userNameProperty() {
		return this.userNameProperty;
	}
	
	/**
	 * Searches the session's inventory for compartments that can store a given stock item.
	 * @param toAdd StockItem to compare against the inventory
	 * @return List of compartments that can hold the item.
	 */
	public List<Compartment> availableCompartments(StockItem toAdd) {
		Inventory currInventory = this.getModel().getInventory();
		return currInventory.availableCompartments(toAdd);
	}
	
	/**
	 * Attempts to add the given stock item to a given compartment
	 * @param toAdd StockItem to store
	 * @param chosenComp Compartment to store stock in
	 */
	public void addItem(StockItem toAdd, Compartment chosenComp) {
		chosenComp.addItem(toAdd);
	}
}
