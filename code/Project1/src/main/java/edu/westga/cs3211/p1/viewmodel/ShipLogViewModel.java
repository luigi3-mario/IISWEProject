package edu.westga.cs3211.p1.viewmodel;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.List;

import edu.westga.cs3211.p1.model.Crew.CrewMate;
import edu.westga.cs3211.p1.model.Inventory.Transaction;
import edu.westga.cs3211.p1.model.Inventory.TransactionFilter;
import edu.westga.cs3211.p1.model.security.SessionManager;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;

/**
 * @version 9 Dec 2025
 * @author Cade Allred
 */

public class ShipLogViewModel extends ViewModel{
	private BooleanProperty showFlammable;
	private BooleanProperty showNonFlammable;
	private BooleanProperty showLiquid;
	private BooleanProperty showNonLiquid;
	private SimpleObjectProperty<CrewMate> selectedCrewMate;
	private Date startDate;
	private Date endDate;
	private ObservableList<CrewMate> crewMates;
	private SimpleObjectProperty<ObservableList<Transaction>> filteredTransactionsProperty;
	private BooleanProperty validDates;
	
	/**
	 * Basic constructor for the ShipLogViewModel class
	 * @param sessionManager
	 */
	
	public ShipLogViewModel() {
		this.initializeProperties();
	}

	private void initializeProperties() {
		this.showFlammable = new SimpleBooleanProperty(true);
		this.showNonFlammable = new SimpleBooleanProperty(true);
		this.showLiquid = new SimpleBooleanProperty(true);
		this.showNonLiquid = new SimpleBooleanProperty(true);
		this.selectedCrewMate = new SimpleObjectProperty<CrewMate>(null);
		this.crewMates = new SimpleListProperty<CrewMate>();
		this.startDate = new Date();
		this.endDate = new Date();
		this.filteredTransactionsProperty = new SimpleObjectProperty<ObservableList<Transaction>>();
	}
	
	/**
	 * @return the showNonLiquid
	 */
	public BooleanProperty showNonLiquid() {
		return showNonLiquid;
	}
	/**
	 * @return the showLiquid
	 */
	public BooleanProperty showLiquid() {
		return showLiquid;
	}
	/**
	 * @return the showNonFlammable
	 */
	public BooleanProperty showNonFlammable() {
		return showNonFlammable;
	}
	/**
	 * @return the showFlammable
	 */
	public BooleanProperty showFlammable() {
		return showFlammable;
	}

	/**
	 * @return the selectedCrewMate
	 */
	public SimpleObjectProperty<CrewMate> selectedCrewMate() {
		return selectedCrewMate;
	}

	/**
	 * @return the crewMates
	 */
	public ObservableList<CrewMate> crewMates() {
		return crewMates;
	}
	
	/**
	 * Filters the transactions by date, special quality, and/or CrewMate
	 */
	public void FilterTransactions() {
		List<Transaction> transactions = this.getModel().getInventory().getLog().getTransactions();
		TransactionFilter filter = new TransactionFilter(this.startDate, this.endDate, this.showFlammable.get(),
				this.showNonFlammable.get(), this.showLiquid.get(), this.showNonLiquid.get(),
				this.selectedCrewMate.get());
		this.filteredTransactionsProperty().getValue().setAll(filter.filter(transactions));
	}

	/**
	 * updates when date properties are changed
	 */
	public void checkDates() {
		if(this.startDate == null || this.endDate == null) {
			this.validDates.set(true);
		} else {
			this.validDates.set(this.startDate.before(this.endDate));
		}
		
	}

	/**
	 * @return the filteredTransactionsProperty
	 */
	public SimpleObjectProperty<ObservableList<Transaction>> filteredTransactionsProperty() {
		return filteredTransactionsProperty;
	}
	
	/**
	 * sets the model
	 * @param model the model
	 */
	@Override
	public void setModel(SessionManager model) {
		super.setModel(model);
		this.filteredTransactionsProperty().getValue().setAll(this.getModel().getInventory().getLog().getTransactions());
	}
	
	/**
	 * sets the start date
	 * @param date
	 */
	
	public void setStartDate(LocalDate date) {
		this.startDate = Date.from(date.atStartOfDay().toInstant(ZoneOffset.UTC));
		this.checkDates();
	}
	
	/**
	 * sets the end date
	 * @param date
	 */
	
	public void setEndDate(LocalDate date) {
		this.endDate = Date.from(date.atStartOfDay().toInstant(ZoneOffset.UTC));
		this.checkDates();
	}
}
