package edu.westga.cs3211.p1.model.Inventory;

import edu.westga.cs3211.p1.model.Crew.CrewMate;
import java.time.LocalDateTime;
/**
 * Represents the transactions in the log
 * @version 17 Nov 2025
 * @author Cade Allred
 */

public class Transaction {
	
	private StockItem addedItem;
	private CrewMate addedBy;
	private LocalDateTime whenAdded;
	private Compartment compartment;
	
	/**
	 * default constructor for the transaction class
	 * @param addedItem the StockItem being added
	 * @param whoAdded the CrewMate adding the item
	 * @param compartment the compartment in which the StockItem was added
	 */
	public Transaction(StockItem addedItem, CrewMate whoAdded, Compartment compartment) {
		this.addedItem = addedItem;
		this.addedBy = whoAdded;
		this.whenAdded = LocalDateTime.now();
	}

	/**
	 * the CrewMate by whom the stock was added
	 * @return addedBy
	 */
	public CrewMate getAddedBy() {
		return this.addedBy;
	}

	/**
	 * the item that was added
	 * @return addedItem
	 */
	public StockItem getAddedItem() {
		return this.addedItem;
	}

	/**
	 * the time at which the item was added
	 * @return whenAdded
	 */
	public LocalDateTime getWhenAdded() {
		return this.whenAdded;
	}
	
	/**
	 * Sets whenAdded for test purposes.
	 * @param whenAdded when the stockItem was added
	 */
	public void setWhenAdded(LocalDateTime whenAdded) {
		this.whenAdded = whenAdded;
	 * the compartment that the item was added to
	 * @return compartment
	 */
	public Compartment getWhereAdded() {
		return this.compartment;
	}
	
	/**
	 * checks if the Transaction took place within the specified times 
	 * @param beginning the beginning
	 * @param end the end
	 * @return true if the Transaction took place between the specified times 
	 */
	public Boolean isInTimeRange(LocalDateTime beginning, LocalDateTime end) {
		return (this.whenAdded.isAfter(beginning) && this.whenAdded.isBefore(end));
	}
	
	/**
	 * ToString method for the Transaction class
	 * @return a String representing the Transaction
	 */
	public String toString() {
		String message = "%s: %s added %d of \"%s\" to compartment \"%s\"\nFlammable: %s, Liquid: %s";
		return(String.format(message, this.whenAdded.toString(), this.addedBy.getName(),
				this.addedItem.getAmount(),this.addedItem.getType(),
				this.compartment.getName(), this.whenAdded.toString(),
				this.addedItem.getIsFlammable().toString(),
				this.addedItem.getIsLiquid().toString()));
	}
}
