package edu.westga.cs3211.p1.model.Inventory;

import java.util.ArrayList;
import java.util.List;

import edu.westga.cs3211.p1.model.Crew.CrewMate;

/**
 * Logs all the activity of the Inventory
 * @version 17 Nov 2025
 * @author Cade Allred
 */
public class Log {
	private List<Transaction> transactions;
	
	/**
	 * Constructor for the log
	 */
	
	public Log() {
		this.transactions = new ArrayList<Transaction>();
	}
	
	/**
	 * adds a Transaction to the Log
	 * @param whoAdded the CrewMate who added the Item
	 * @param item the item that was added
	 * @param compartment the compartment to which the item was added
	 */
	public void addTransaction(CrewMate whoAdded, StockItem item, Compartment compartment) {
		this.transactions.add(new Transaction(item, whoAdded, compartment));
	}
	
	/**
	 * gets a List of all Transactions
	 * @return transactions
	 */
	public List<Transaction> getTransactions() {
		return this.transactions;
	}
}
