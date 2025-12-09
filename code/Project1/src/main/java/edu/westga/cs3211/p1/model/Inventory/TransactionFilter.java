package edu.westga.cs3211.p1.model.Inventory;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.*;

import edu.westga.cs3211.p1.model.Crew.CrewMate;

/**
 * @version 7 Dec 2025
 * @author Cade Allred
 */

public class TransactionFilter {
	private LocalDateTime startDateTime;
	private LocalDateTime endDateTime;
	
	private boolean includeFlammable;
	private boolean includeNonFlammable;
	private boolean includeLiquid;
	private boolean includeNonLiquid;
	private CrewMate selectedCrewMate;
	
	/**
	 * Default constructor for the TransactionFilter class 
	 * @param startDate the starting date. If left blank, all transactions before the end date are included.
	 * @param endDate the end date. If left blank, all transactions after the starting date are included.
	 * @param includeFlammable whether or not transactions involving flammable objects are included
	 * @param includeNonFlammable whether or not transactions including non-flammable objects are included
	 * @param includeLiquid whether or not transactions involving liquids are included
	 * @param includeNonLiquid whether or not transactions involving non-liquids are included
	 * @param selectedCrewMate the crewMate whose transactions are being observed. If null, all crewMates will be included.
	 */
	public TransactionFilter(Date startDate, Date endDate, boolean includeFlammable, boolean includeNonFlammable,
			boolean includeLiquid, boolean includeNonLiquid, CrewMate selectedCrewMate) {
		if(startDate == null) {
			this.startDateTime = this.convertToLocalDateTime(new Date(Long.MIN_VALUE));
		} else {
			this.startDateTime = this.convertToLocalDateTime(startDate);
		}
		if(endDate == null) {
			this.endDateTime = this.convertToLocalDateTime(new Date(Long.MAX_VALUE));
		} else {
			this.endDateTime = this.convertToLocalDateTime(endDate);
		}
		this.includeFlammable = includeFlammable;
		this.includeNonFlammable = includeNonFlammable;
		this.includeLiquid = includeLiquid;
		this.includeNonLiquid = includeNonLiquid;
		this.selectedCrewMate = selectedCrewMate;
	}
	
	private LocalDateTime convertToLocalDateTime(Date date) {
		Instant instant = date.toInstant();
		return instant.atZone(ZoneId.systemDefault()).toLocalDateTime();
	}
	
	private boolean includes(Transaction transaction) {
		if(this.excludeBecauseFlammable(transaction)) {
			return false;
		}
		if(this.excludeBecausenotFlammable(transaction)) {
			return false;
		}
		if(this.excludeBecauseLiquid(transaction)) {
			return false;
		}
		if(this.excludeBecauseNotLiquid(transaction)) {
			return false;
		}
		if(this.excludeBecauseTimeRange(transaction)) {
			return false;
		}
		if(this.excludeBecauseCrewMate(transaction)) {
			return false;
		}
		return true;
	}
	
	private boolean excludeBecauseFlammable(Transaction transaction) {
		return(!(this.includeFlammable) && transaction.getAddedItem().getIsFlammable());
	}
	
	private boolean excludeBecausenotFlammable(Transaction transaction) {
		return(!(this.includeNonFlammable) && !transaction.getAddedItem().getIsFlammable());
	}
	
	private boolean excludeBecauseLiquid(Transaction transaction) {
		return(!(this.includeLiquid) && (transaction.getAddedItem().getIsLiquid()));
	}
	
	private boolean excludeBecauseNotLiquid(Transaction transaction) {
		return(!(this.includeNonLiquid) && (!transaction.getAddedItem().getIsLiquid()));
	}
	
	private boolean excludeBecauseTimeRange(Transaction transaction) {
		return(!(transaction.isInTimeRange(this.startDateTime, this.endDateTime)));
	}
	
	private boolean excludeBecauseCrewMate(Transaction transaction) {
		if(this.selectedCrewMate == null) {
			return false;
		}
		return(!transaction.getAddedBy().equals(this.selectedCrewMate));
	}
	
	public List<Transaction> filter(List<Transaction> items){
		return items.stream().filter(transaction -> this.includes(transaction)).toList();
	}
}
