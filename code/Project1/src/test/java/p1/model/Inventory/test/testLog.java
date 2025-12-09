package p1.model.Inventory.test;

import static org.junit.jupiter.api.Assertions.*;

import java.text.DateFormat;
import java.text.ParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.*;
import java.time.LocalDateTime;
import java.util.GregorianCalendar;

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
	private static final Compartment aft = new Compartment("aft", 500, true, true);
	private static final CrewMate defaultCrewMate = new CrewMate("me", "lol", CrewMateRole.CrewMate);
	private static final CrewMate crewMate2 = new CrewMate("you", "lol", CrewMateRole.CrewMate);
	
	private static Date date1 = new GregorianCalendar(1990, Calendar.JANUARY, 1).getTime();
	private static Date date2 = new GregorianCalendar(1990, Calendar.JANUARY, 2).getTime();
	private static Date date3 = new GregorianCalendar(1990, Calendar.JANUARY, 3).getTime();
	private static Date date4 = new GregorianCalendar(1990, Calendar.JANUARY, 4).getTime();
	private static Date date5 = new GregorianCalendar(1990, Calendar.JANUARY, 5).getTime();
	
	private static final StockItem defaultItem1 = new StockItem("nothing", 5, false, false, false);
	private static final StockItem defaultItemFlammable = new StockItem("nothing", 5, false, true, false);
	private static final StockItem defaultItemLiquid = new StockItem("nothing", 5, false, false, true);
	
	private static final TransactionTestDouble transaction1 = new TransactionTestDouble(defaultItem1, defaultCrewMate, aft, date1);
	private static final TransactionTestDouble transaction2 = new TransactionTestDouble(defaultItemFlammable, defaultCrewMate, aft, date3);
	private static final TransactionTestDouble transaction3 = new TransactionTestDouble(defaultItemLiquid, crewMate2, aft, date5);
	
	private static final List<Transaction> transactions = Arrays.asList(transaction1, transaction2, transaction3);
	
	private static final TransactionFilter noFlammable = new TransactionFilter(null, null, false, true, true, true, null);
	private static final TransactionFilter onlyFlammable = new TransactionFilter(null, null, true, false, true, true, null);
	private static final TransactionFilter noLiquid = new TransactionFilter(null, null, true, true, false, true, null);
	private static final TransactionFilter onlyLiquid = new TransactionFilter(null, null, true, true, true, false, null);
	private static final TransactionFilter onlyDefaultCrewMate = new TransactionFilter(null, null, true, true, true, true, defaultCrewMate);
	private static final TransactionFilter onlyBeforeDate = new TransactionFilter(null, date4, true, true, true, true, null);
	private static final TransactionFilter onlyAfterDate = new TransactionFilter(date2, null, true, true, true, true, null);
	
	
	public testLog() {
		List<Compartment> compartments = new ArrayList<Compartment>();
		compartments.add(aft);
		this.inventory = new InventoryTestDouble(compartments);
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
	void testNoFlammable() {
		List<Transaction> transactionsFilteredThroughNoFlammable = noFlammable.filter(transactions);
		assert(transactionsFilteredThroughNoFlammable.contains(transaction1));
		assertFalse(transactionsFilteredThroughNoFlammable.contains(transaction2));
		assert(transactionsFilteredThroughNoFlammable.contains(transaction3));
	}
	
	@Test
	void testOnlyFlammable() {
		List<Transaction> transactionsFilteredThroughOnlyFlammable = onlyFlammable.filter(transactions);
		assertFalse(transactionsFilteredThroughOnlyFlammable.contains(transaction1));
		assert(transactionsFilteredThroughOnlyFlammable.contains(transaction2));
		assertFalse(transactionsFilteredThroughOnlyFlammable.contains(transaction3));
		
	}
	
	@Test
	void testNoLiquid() {
		List<Transaction> transactionsFilteredThroughNoLiquid = noLiquid.filter(transactions);
		assert(transactionsFilteredThroughNoLiquid.contains(transaction1));
		assert(transactionsFilteredThroughNoLiquid.contains(transaction2));
		assertFalse(transactionsFilteredThroughNoLiquid.contains(transaction3));
	}
	
	@Test
	void testOnlyLiquid() {
		List<Transaction> transactionsFilteredThroughOnlyLiquid = onlyLiquid.filter(transactions);
		assertFalse(transactionsFilteredThroughOnlyLiquid.contains(transaction1));
		assertFalse(transactionsFilteredThroughOnlyLiquid.contains(transaction2));
		assert(transactionsFilteredThroughOnlyLiquid.contains(transaction3));
	}
	
	@Test
	void testOnlyDefaultCrewMate() {
		List<Transaction> transactionsFilteredThroughOnlyDefauldCrewMate = onlyDefaultCrewMate.filter(transactions);
		assert(transactionsFilteredThroughOnlyDefauldCrewMate.contains(transaction1));
		assert(transactionsFilteredThroughOnlyDefauldCrewMate.contains(transaction2));
		assertFalse(transactionsFilteredThroughOnlyDefauldCrewMate.contains(transaction3));
	}
	
	@Test
	void testOnlyBeforeDate() {
		List<Transaction> transactionsFilteredThroughOnlyBeforeDate = onlyBeforeDate.filter(transactions);
		assert(transactionsFilteredThroughOnlyBeforeDate.contains(transaction1));
		assert(transactionsFilteredThroughOnlyBeforeDate.contains(transaction2));
		assertFalse(transactionsFilteredThroughOnlyBeforeDate.contains(transaction3));
	}
	
	@Test
	void testOnlyAfterDate() {
		List<Transaction> transactionsFilteredThroughOnlyAfterDate = onlyAfterDate.filter(transactions);
		assertFalse(transactionsFilteredThroughOnlyAfterDate.contains(transaction1));
		assert(transactionsFilteredThroughOnlyAfterDate.contains(transaction2));
		assert(transactionsFilteredThroughOnlyAfterDate.contains(transaction3));
	}
}
