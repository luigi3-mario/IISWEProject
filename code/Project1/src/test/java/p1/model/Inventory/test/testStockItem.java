package p1.model.Inventory.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.p1.model.Inventory.StockItem;

class testStockItem {
	

	@Test
	void testPerishableItem() {
		StockItem item = new StockItem("testItem", 6, true, true, true);
		item.setExpirationDate("20 AUG 2015");
		assert(item.getExpirationDate().equals("20 AUG 2015"));
	}
	
	@Test
	void testNonPerishableItem() {
		StockItem item = new StockItem("testItem", 5, false, false, false);
		assertThrows(UnsupportedOperationException.class, 
				() -> {
					item.setExpirationDate("this should fail");
				});
	}
	
	@Test
	void testConstructor() {
		StockItem item = new StockItem("testItem", 6, true, true, true);
		assertAll(
				() -> {assert(item.getType().equals("testItem"));},
				() -> {assert(item.getAmount() == 6);},
				() -> {assert(item.getIsPerishable());},
				() -> {assert(item.getIsFlammable());},
				() -> {assert(item.getIsLiquid());},
				() -> {assert(item.toString().equals("testItem: 6"));}
				);
	}
	

}
