package p1.model.Inventory.test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.p1.model.Crew.CrewMate;
import edu.westga.cs3211.p1.model.Crew.CrewMateRole;
import edu.westga.cs3211.p1.model.Inventory.Compartment;
import edu.westga.cs3211.p1.model.Inventory.Inventory;
import edu.westga.cs3211.p1.model.Inventory.StockItem;
import edu.westga.cs3211.p1.model.Inventory.Transaction;
import edu.westga.cs3211.p1.model.Inventory.TransactionFilter;

class testLog {
	private Inventory inventory;
	private static final StockItem defaultItem1 = new StockItem("nothing", 5, false, false, false);
	private static final Compartment aft = new Compartment("aft", 500, false, false);
	private static final CrewMate defaultCrewMate = new CrewMate("me", "lol", CrewMateRole.CrewMate);
	private static final StockItem defaultItemFlammable = new StockItem("nothing", 5, false, true, false);
	private static final StockItem defaultItemLiquid = new StockItem("nothing", 5, false, false, true);
	
	private static final TransactionFilter noFlammable = new TransactionFilter(null, null, false, true, true, true, null);
	
	
	public testLog() {
		List<Compartment> compartments = new ArrayList<Compartment>();
		compartments.add(aft);
		this.inventory = new Inventory(compartments);
		this.inventory.addItemToInventory(aft, defaultItem1, defaultCrewMate);
		this.inventory.addItemToInventory(aft, defaultItemFlammable, defaultCrewMate);
		this.inventory.addItemToInventory(aft, defaultItemLiquid, defaultCrewMate);
	}

	@Test
	void testLogShouldIncludeTransactions() {
		List<Transaction> transactions = this.inventory.getLog().getTransactions();
		Transaction transaction = transactions.getFirst();
		assert(transaction.getAddedBy().equals(defaultCrewMate));
		assert(transaction.getAddedItem().equals(defaultItem1));
		assert(transaction.getWhenAdded().until(LocalDateTime.now(), ChronoUnit.SECONDS) < 5);
	}
	
	@Test
	void testTransactionTimeRange() {
		Transaction transaction1 = this.inventory.getLog().getTransactions().getFirst();
		assertFalse(transaction1.isInTimeRange(LocalDateTime.now(), LocalDateTime.MAX));
		assert(transaction1.isInTimeRange(LocalDateTime.MIN, LocalDateTime.now()));
	}
	
	@Test
	void testTransactionFilter() {
		
	}
}
