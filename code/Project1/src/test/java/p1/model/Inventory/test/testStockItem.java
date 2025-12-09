package p1.model.Inventory.test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.p1.model.Inventory.StockItem;

class testStockItem {
	

	@Test
	void testPerishableItem() {
		StockItem item = new StockItem("testItem", 6, true, true, true);
		LocalDate testDate = LocalDate.of(2015, 8, 20);
		item.setExpirationDate(testDate);
		assert(item.getExpirationDate().equals(testDate));
	}
	
	@Test
	void testNonPerishableItem() {
		StockItem item = new StockItem("testItem", 5, false, false, false);
		LocalDate testDate = LocalDate.of(1983, 1, 1);
		assertThrows(UnsupportedOperationException.class, 
				() -> {
					item.setExpirationDate(testDate);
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
