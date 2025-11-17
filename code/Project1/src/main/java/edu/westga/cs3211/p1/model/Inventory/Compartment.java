package edu.westga.cs3211.p1.model.Inventory;

import java.util.List;
import java.util.ArrayList;

public class Compartment {
	private int capacity;
	private int remainingCapacity;
	private Boolean canHoldFlammable;
	private Boolean canHoldLiquid;
	private List<StockItem> contents;
	private String name;
	
	public int getCapacity() {
		return this.capacity;
	}
	
	public int getRemainingCapacity() {
		return this.remainingCapacity;
	}

	public List<StockItem> getContents(){
		return this.contents;
	}
	
	public Boolean canHold(StockItem item) {
		if(this.checkSpecialPropertyCompatibility(this.canHoldFlammable, item.getIsFlammable())
				&& this.checkSpecialPropertyCompatibility(this.canHoldLiquid, item.getIsLiquid())) {
			return this.remainingCapacity >= item.getAmount();
		}
		else {
			return false;
		}
	}
	
	private Boolean checkSpecialPropertyCompatibility(Boolean containerProperty, Boolean itemProperty) {
		if(containerProperty) {
			return true;
		}
		else {
			return containerProperty == itemProperty;
		}
	}
	
	public Compartment(String name, int capacity, Boolean canHoldFlammable, Boolean canHoldLiquid) {
		this.name = name;
		this.contents = new ArrayList<StockItem>();
		this.capacity = capacity;
		this.remainingCapacity = capacity;
		this.canHoldFlammable = canHoldFlammable;
		this.canHoldLiquid = canHoldLiquid;
	}

	public Boolean getCanHoldLiquid() {
		return canHoldLiquid;
	}

	public Boolean getCanHoldFlammable() {
		return canHoldFlammable;
	}

	public String getName() {
		return name;
	}
	
	public void addItem(StockItem item) {
		if(!this.canHold(item)) {
			String message = "Error: compartment %s cannot hold item %s";
			message = String.format(message, this, item);
			throw new IllegalArgumentException(message);
		}
		else {
			this.contents.add(item);
			this.remainingCapacity -= item.getAmount();
		}
	}
	
	public String toString() {
		return this.name;
	}
}
