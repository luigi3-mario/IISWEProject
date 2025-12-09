package p1.model.Inventory.test;

import java.time.LocalDateTime;

import edu.westga.cs3211.p1.model.Crew.CrewMate;
import edu.westga.cs3211.p1.model.Inventory.Compartment;
import edu.westga.cs3211.p1.model.Inventory.Log;
import edu.westga.cs3211.p1.model.Inventory.StockItem;
import edu.westga.cs3211.p1.model.Inventory.Transaction;

public class LogTestDouble extends Log {
	
	private LocalDateTime currentDateTime;
	
	public LogTestDouble(LocalDateTime currentDateTime) {
		super();
		this.currentDateTime = currentDateTime;
	}
	
	@Override
	public void addTransaction(CrewMate whoAdded, StockItem item, Compartment compartment) {
		super.getTransactions().add(new TransactionTestDouble(item, whoAdded, compartment, this.currentDateTime));
	}
	
	public void setCurrentDateTime(LocalDateTime dateTime) {
		this.currentDateTime = dateTime;
	}

}
