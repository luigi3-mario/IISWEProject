package edu.westga.cs3211.p1.viewmodel;

import java.util.List;

import edu.westga.cs3211.p1.model.Inventory.Compartment;
import edu.westga.cs3211.p1.model.Inventory.Inventory;
import edu.westga.cs3211.p1.model.Inventory.StockItem;

public class AddStockViewModel extends ViewModel{
	
	public List<Compartment> availableCompartments(StockItem toAdd) {
		Inventory currInventory = this.getModel().getInventory();
		return currInventory.availableCompartments(toAdd);
	}
}
