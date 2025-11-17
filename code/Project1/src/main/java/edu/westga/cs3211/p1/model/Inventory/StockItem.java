package edu.westga.cs3211.p1.model.Inventory;

public class StockItem {
	private String type;
	private int amount;
	private Boolean isLiquid;
	private Boolean isFlammable;
	private Boolean isPerishable;
	private String expirationDate;
	
	public static StockItem defaultItem = new StockItem("nothing", 5, false, false, false);
	public static StockItem defaultFlammable = new StockItem("flammable nothing", 5, false, true, false);
	
	public String getType() {
		return this.type;
	}

	public Boolean getIsPerishable() {
		return isPerishable;
	}
	

	public Boolean getIsFlammable() {
		return isFlammable;
	}

	public Boolean getIsLiquid() {
		return isLiquid;
	}
	
	public StockItem(String type, int amount, Boolean isPerishable, Boolean isFlammable, Boolean isLiquid) {
		this.amount = amount;
		this.type = type;
		this.isPerishable = isPerishable;
		this.isFlammable = isFlammable;
		this.isLiquid = isLiquid;
		this.expirationDate = "n/a";
	}

	public String getExpirationDate() {
		return expirationDate;
	}

	public void setExpirationDate(String expirationDate) {
		if(this.isPerishable) {
			this.expirationDate = expirationDate;
		}
		else {
			throw new UnsupportedOperationException("Error: non-perishable item cannot have expiration date");
		}
	}

	public int getAmount() {
		return amount;
	}
	
	public String toString() {
		return String.format("%s: %d", this.type, this.amount);
	}

}
