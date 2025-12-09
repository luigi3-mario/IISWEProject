package edu.westga.cs3211.p1.model.Inventory;

import java.util.List;
import java.util.ArrayList;
/**
 * The places where StockItems are stored
 * @version 17 Nov 2025
 * @author Cade Allred
 */

public class Compartment {
	private int capacity;
	private int remainingCapacity;
	private Boolean canHoldFlammable;
	private Boolean canHoldLiquid;
	private List<StockItem> contents;
	private String name;
	
	/**
	 * constructor for the Compartment class
	 * @param name the name of the compartment
	 * @param capacity the amount it can hold
	 * @param canHoldFlammable whether it can safely hold flammable items
	 * @param canHoldLiquid whether it can hold liquid
	 */
	public Compartment(String name, int capacity, Boolean canHoldFlammable, Boolean canHoldLiquid) {
		this.name = name;
		this.contents = new ArrayList<StockItem>();
		this.capacity = capacity;
		this.remainingCapacity = capacity;
		this.canHoldFlammable = canHoldFlammable;
		this.canHoldLiquid = canHoldLiquid;
	}
	
	/**
	 * the amount the Compartment can hold
	 * @return the capacity
	 */
	public int getCapacity() {
		return this.capacity;
	}
	
	/**
	 * the capacity remaining in the Compartment
	 * @return the remaining capacity
	 */
	public int getRemainingCapacity() {
		return this.remainingCapacity;
	}

	/**
	 * gets the contents of the compartment
	 * @return the contents
	 */
	public List<StockItem> getContents() {
		return this.contents;
	}
	
	/**
	 * checks if the compartment can hold a particular item
	 * @param item the item that could be held
	 * @return true if the Compartment can hold the item, otherwise false
	 */
	public Boolean canHold(StockItem item) {
		if (this.checkSpecialPropertyCompatibility(this.canHoldFlammable, item.getIsFlammable())
				&& this.checkSpecialPropertyCompatibility(this.canHoldLiquid, item.getIsLiquid())) {
			return this.remainingCapacity >= item.getAmount();
		} else {
			return false;
		}
	}
	
	private Boolean checkSpecialPropertyCompatibility(Boolean containerProperty, Boolean itemProperty) {
		if (containerProperty) {
			return true;
		} else {
			return containerProperty == itemProperty;
		}
	}

	/**
	 * whether the Compartment can hold liquids
	 * @return true if can hold liquid, otherwise false
	 */
	public Boolean getCanHoldLiquid() {
		return this.canHoldLiquid;
	}

	/**
	 * whether the compartment can hold flammable objects safely
	 * @return canHoldFlammable
	 */
	public Boolean getCanHoldFlammable() {
		return this.canHoldFlammable;
	}

	/**
	 * the name of the compartment
	 * @return the name
	 */
	public String getName() {
		return this.name;
	}
	
	/**
	 * adds an item to the compartment and updates the remaining capacity
	 * @param item the item being added
	 */
	public void addItem(StockItem item) {
		if (!this.canHold(item)) {
			String message = "Error: compartment %s cannot hold item %s";
			message = String.format(message, this, item);
			throw new IllegalArgumentException(message);
		} else {
			this.contents.add(item);
			this.remainingCapacity -= item.getAmount();
		}
	}
	
	/**
	 * the string representing the compartment
	 * @return the string representation of the Compartment
	 */
	public String toString() {
		return this.name + ", Storage left: " + this.remainingCapacity + "/" + this.capacity;
	}
}
