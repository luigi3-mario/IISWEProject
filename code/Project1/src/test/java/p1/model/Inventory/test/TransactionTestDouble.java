package p1.model.Inventory.test;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import edu.westga.cs3211.p1.model.Crew.CrewMate;
import edu.westga.cs3211.p1.model.Inventory.Compartment;
import edu.westga.cs3211.p1.model.Inventory.StockItem;
import edu.westga.cs3211.p1.model.Inventory.Transaction;

public class TransactionTestDouble extends Transaction{
	public TransactionTestDouble(StockItem item, CrewMate whoAdded, Compartment compartment, LocalDateTime whenAdded) {
		super(item, whoAdded, compartment);
		super.setWhenAdded(whenAdded);
	}
	
	public TransactionTestDouble(StockItem item, CrewMate whoAdded, Compartment compartment, Date date) {
		super(item, whoAdded, compartment);
		LocalDateTime whenAdded = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
		super.setWhenAdded(whenAdded);
	}
}
