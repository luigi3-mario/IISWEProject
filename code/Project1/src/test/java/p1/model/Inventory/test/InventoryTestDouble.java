package p1.model.Inventory.test;

import edu.westga.cs3211.p1.model.Inventory.Inventory;
import edu.westga.cs3211.p1.model.Inventory.Log;

import java.time.LocalDateTime;
import java.util.List;

import edu.westga.cs3211.p1.model.Inventory.Compartment;

public class InventoryTestDouble extends Inventory {
	
	private LocalDateTime currentDateTime;
	private LogTestDouble logTestDouble;
	
	public InventoryTestDouble (List<Compartment> compartments) {
		super(compartments);
		this.logTestDouble = new LogTestDouble(LocalDateTime.now());
		this.setDateTime(LocalDateTime.now());
	}
	
	public void setDateTime(LocalDateTime dateTime) {
		this.currentDateTime = dateTime;
		this.logTestDouble.setCurrentDateTime(dateTime);
	}
	
	public LocalDateTime getDateTime() {
		return this.currentDateTime;
	}
	
	@Override
	public Log getLog() {
		return this.logTestDouble;
	}
	
	
}
