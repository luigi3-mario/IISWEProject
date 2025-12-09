package edu.westga.cs3211.p1.model.Inventory;

import java.time.LocalDate;
import java.util.Date;

/**
 * represents an item in the ship's inventory
 * @version 17 Nov 2025
 * @author Cade Allred
 */
public class StockItem {
	
	public static final StockItem DEFAULT_ITEM = new StockItem("nothing", 5, false, false, false);
	public static final StockItem DEFAULT_FLAMMABLE = new StockItem("flammable nothing", 5, false, true, false);
	
	private String type;
	private int amount;
	private Boolean isLiquid;
	private Boolean isFlammable;
	private Boolean isPerishable;
	private LocalDate expirationDate;
	
	/**
	 * constructor for the StockItem class
	 * @param type the type of item
	 * @param amount the amount of the item
	 * @param isPerishable whether the item is perishable
	 * @param isFlammable whether the item is flammable
	 * @param isLiquid whether the item is liquid
	 */
	public StockItem(String type, int amount, Boolean isPerishable, Boolean isFlammable, Boolean isLiquid) {
		this.amount = amount;
		this.type = type;
		this.isPerishable = isPerishable;
		this.isFlammable = isFlammable;
		this.isLiquid = isLiquid;
		this.expirationDate = null;
	}
	
	/**
	 * the type of item
	 * @return the type
	 */
	public String getType() {
		return this.type;
	}

	/**
	 * whether the item is perishable
	 * @return isPerishable
	 */
	public Boolean getIsPerishable() {
		return this.isPerishable;
	}
	
	/**
	 * whether the item is flammable
	 * @return isFlammable
	 */
	public Boolean getIsFlammable() {
		return this.isFlammable;
	}

	/**
	 * whether the item is liquid
	 * @return isLiquid
	 */
	public Boolean getIsLiquid() {
		return this.isLiquid;
	}

	/**
	 * the StockItem's expiration date
	 * @return the expiration date
	 */
	public LocalDate getExpirationDate() {
		return this.expirationDate;
	}

	/**
	 * sets the expiration date
	 * @param expirationDate the expiration date
	 */
	public void setExpirationDate(LocalDate expirationDate) {
		if (this.isPerishable) {
			this.expirationDate = expirationDate;
		} else {
			throw new UnsupportedOperationException("Error: non-perishable item cannot have expiration date");
		}
	}

	/**
	 * the amount of the item
	 * @return amount
	 */
	public int getAmount() {
		return this.amount;
	}
	
	/**
	 * a string representing the StockItem
	 * @return the String representation of the StockItem
	 */
	public String toString() {
		return String.format("%s: %d", this.type, this.amount);
	}

}
