package edu.westga.cs3211.p1.model.Inventory;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

	public void AddStock() {
		
	}
	
	private List<Compartment> compartments;
	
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
	}
}
