package edu.westga.cs3211.p1.model.Inventory;

import edu.westga.cs3211.p1.model.Crew.CrewMate;
import java.time.LocalDateTime;

public class Transaction {
	
	private StockItem addedItem;
	private CrewMate addedBy;
	private LocalDateTime whenAdded;
	private Compartment compartment;
	
	public Transaction(StockItem addedItem, CrewMate whoAdded, Compartment compartment) {
		this.addedItem = addedItem;
		this.addedBy = whoAdded;
		this.whenAdded = LocalDateTime.now();
	}

	public CrewMate getAddedBy() {
		return addedBy;
	}

	public StockItem getAddedItem() {
		return addedItem;
	}

	public LocalDateTime getWhenAdded() {
		return whenAdded;
	}
	
	public Boolean isInTimeRange(LocalDateTime beginning, LocalDateTime end) {
		return(this.whenAdded.isAfter(beginning) && this.whenAdded.isBefore(end));
	}
}
