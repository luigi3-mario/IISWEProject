package edu.westga.cs3211.p1.model.Inventory;

import java.util.ArrayList;
import java.util.List;

import edu.westga.cs3211.p1.model.Crew.CrewMate;

public class Inventory {
	
	private List<Compartment> compartments;
	private Log log;
	
	public List<Compartment> availableCompartments(StockItem newItem){
		List<Compartment> CompartmentsWithCapacity = new ArrayList<Compartment>();
		for(Compartment compartment : this.compartments) {
			if(compartment.canHold(newItem)) {
				CompartmentsWithCapacity.add(compartment);
			}
		}
		return CompartmentsWithCapacity;
	}
	
	public Inventory(List<Compartment> compartments) {
		this.compartments = compartments;
		this.log = new Log();
	}
	
	public List<Compartment> getCompartments() {
		return this.compartments;
	}
	
	public void addItemToInventory(Compartment compartment, StockItem item, CrewMate whoAdded) {
		compartment.addItem(item);
		this.getLog().addTransaction(whoAdded, item, compartment);
	}

	public Log getLog() {
		return log;
	}
}
