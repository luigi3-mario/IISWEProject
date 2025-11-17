package edu.westga.cs3211.p1.model.login;

import java.io.File;
import java.io.FileNotFoundException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import edu.westga.cs3211.p1.Main;

public class TextDecoder {

	private Map<String, String> StringMap;
	private Scanner scanner;
	
	public TextDecoder(String filePath) throws FileNotFoundException {
		URL fileURL = Main.class.getResource(filePath);
		String fileLocation = fileURL.getFile();
		File file = new File(fileLocation);
		this.scanner = new Scanner(file);
		this.decodeFileToMap();
	}
	
	public void decodeFileToMap(){
		Map<String, String> decodeResult = new HashMap<String, String>();
		String nextLine;
		String[] lineValues;
		
		while(this.scanner.hasNextLine()) {
			nextLine = this.scanner.nextLine();
			lineValues = nextLine.split(":");
			decodeResult.put(lineValues[0], lineValues[1]);
			}
		this.StringMap = decodeResult;
	}

	public Map<String, String> getStringMap(){
		return this.StringMap;
	}
}