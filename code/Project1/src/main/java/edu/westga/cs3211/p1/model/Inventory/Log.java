package edu.westga.cs3211.p1.model.Inventory;

import java.util.ArrayList;
import java.util.List;

import edu.westga.cs3211.p1.model.Crew.CrewMate;

public class Log {
	private List<Transaction> transactions;
	
	public Log() {
		this.transactions = new ArrayList<Transaction>();
	}
	
	public void addTransaction(CrewMate whoAdded, StockItem item, Compartment compartment) {
		this.transactions.add(new Transaction(item, whoAdded, compartment));
	}
	
	public List<Transaction> getTransactions(){
		return this.transactions;
	}
}
