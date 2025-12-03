package p1.model.Inventory.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.p1.model.Inventory.Compartment;
import edu.westga.cs3211.p1.model.Inventory.Inventory;
import edu.westga.cs3211.p1.model.Inventory.StockItem;

class TestInventory {
	private Compartment aft;
	private Compartment noSpace;
	private List<Compartment> compartments;
	private Inventory inventory;
	
	public TestInventory() {
		this.aft = new Compartment("aft", 500, false, false);
		this.noSpace = new Compartment("noSpace", 0, false, false);
		this.compartments = new ArrayList<Compartment>();
		this.compartments.add(aft);
		this.inventory = new Inventory(this.compartments);
	}
			
	@Test
	void testContainsAft() {
		assert(this.inventory.getCompartments().equals(this.compartments));
		assert(this.inventory.availableCompartments(StockItem.DEFAULT_ITEM).contains(aft));
		assertFalse(this.inventory.availableCompartments(StockItem.DEFAULT_ITEM).contains(noSpace));
		assertFalse(this.inventory.availableCompartments(StockItem.DEFAULT_FLAMMABLE).contains(aft));
	}

}
