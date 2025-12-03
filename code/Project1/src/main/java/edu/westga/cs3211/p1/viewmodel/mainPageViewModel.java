package edu.westga.cs3211.p1.viewmodel;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class mainPageViewModel {

	private StringProperty output;
	
	private StringProperty input;
	
	public mainPageViewModel() {
		this.input = new SimpleStringProperty("");
		this.output = new SimpleStringProperty("");
	}
	
	public void ask(String Message) {
		this.output.setValue(Message);
	}
	
	public StringProperty output() {
		return this.output;
	}
	
	public StringProperty input() {
		return this.input;
	}
}
