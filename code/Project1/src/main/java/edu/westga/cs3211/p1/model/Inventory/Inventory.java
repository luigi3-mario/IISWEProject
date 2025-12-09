package edu.westga.cs3211.p1.model.Inventory;

import java.util.ArrayList;
import java.util.List;

import edu.westga.cs3211.p1.model.Crew.CrewMate;

/**
 * Class representing the entire inventory of the ship
 * @version 17 Nov 2025
 * @author Cade Allred
 */
public class Inventory {
	
	private List<Compartment> compartments;
	private Log log;
	
	/**
	 * Constructor for the Inventory
	 * @param compartments the compartments that are part of the Inventory
	 */
	public Inventory(List<Compartment> compartments) {
		this.compartments = compartments;
		this.log = new Log();
	}
	
	/**
	 * gets a list of compartments that can fit a new item
	 * @param newItem the item being added
	 * @return a List of compartments that can fit the item
	 */
	public List<Compartment> availableCompartments(StockItem newItem) {
		List<Compartment> compartmentsWithCapacity = new ArrayList<Compartment>();
		for (Compartment compartment : this.compartments) {
			if (compartment.canHold(newItem)) {
				compartmentsWithCapacity.add(compartment);
			}
		}
		return compartmentsWithCapacity;
	}
	
	/**
	 * gets the Compartments that are on the ship
	 * @return the Compartments
	 */
	public List<Compartment> getCompartments() {
		return this.compartments;
	}
	
	/**
	 * adds an item to the specified compartment and records it in the log
	 * @param compartment the compartment to which the item is being added
	 * @param item the item being added
	 * @param whoAdded the CrewMate who added the item
	 */
	public void addItemToInventory(Compartment compartment, StockItem item, CrewMate whoAdded) {
		compartment.addItem(item);
		this.getLog().addTransaction(whoAdded, item, compartment);
	}

	/**
	 * gets the log
	 * @return the log
	 */
	public Log getLog() {
		return this.log;
	}
}
