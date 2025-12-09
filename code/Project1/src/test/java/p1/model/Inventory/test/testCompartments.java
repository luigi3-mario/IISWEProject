package p1.model.Inventory.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.p1.model.Inventory.Compartment;
import edu.westga.cs3211.p1.model.Inventory.StockItem;

import java.lang.IllegalArgumentException;

class testCompartments {
	
	private final Compartment normalCompartment = new Compartment("normalCompartment", 500, false, false);
	private final Compartment flammableCompartment = new Compartment("flammableCompartment", 500, true, false);
	private final Compartment liquidCompartment = new Compartment("liquidCompartment", 500, false, true);
	
	@Test
	void testCompartmentConstructor() {
		assertAll(
		() -> {
			assert(this.normalCompartment.getName().equals("normalCompartment"));
		},
		() ->{
			assert(this.normalCompartment.getCapacity() == 500);
		},
		() ->{
			assertFalse(this.normalCompartment.getCanHoldFlammable());
		},
		() ->{
			assertFalse(this.normalCompartment.getCanHoldLiquid());
		}
		);
	}

	@Test
	void testOnlySomeCompartmentsCanHoldLiquid() {
		StockItem item = new StockItem("beer", 5, true, false, true);
		assertAll(
				() -> {assertFalse(this.normalCompartment.canHold(item));},
				() -> {assert(this.liquidCompartment.canHold(item));}
				);
		
	}
	
	@Test
	void testOnlySomeCompartmentsCanHoldFlammable() {
		StockItem item = new StockItem("crudeOil", 5, false, true, false);
		assertAll(
				() -> {assertFalse(this.normalCompartment.canHold(item));},
				() -> {assert(this.flammableCompartment.canHold(item));}
				);
	}
	
	@Test
	void testAddItem() {
		StockItem item = new StockItem("gold", 5, false, false, false);
		this.normalCompartment.addItem(item);
		assert(this.normalCompartment.getContents().contains(item));
		assertEquals(this.normalCompartment.getRemainingCapacity(), 
				this.normalCompartment.getCapacity() - item.getAmount());
	}
	
	@Test
	void testCompartmentToString() {
		assert(this.normalCompartment.toString().startsWith("normalCompartment, Storage left: "));
	}
	
	@Test
	void testAddItemTooLarge() {
		StockItem item = new StockItem("gold", 1000, false, false, false);
		assertThrows(IllegalArgumentException.class, 
				() -> {this.normalCompartment.addItem(item);}
				);
	}

}
