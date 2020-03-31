package controller.IO;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.LineIterator;

import model.Pair;
 

public class ConcreteReaderRoutine implements ReaderRoutine {

    private Map<String, String> readVariables = new HashMap<String, String>();
    private final Set<String> expectedVariables = new TreeSet<String>();
    private final Set<Pair<Integer, Integer>> expectedValues = new TreeSet<>();
	
	
	public ConcreteReaderRoutine() {
		this.expectedVariables.add("WIDTH");
		this.expectedVariables.add("HEIGHT");
	}

    public void read(File configurations) throws IOException{
		LineIterator it = FileUtils.lineIterator(configurations, "UTF-8");
		 try {
			 while (it.hasNext()) {
		     String line = it.nextLine();
		     Scanner sc = new Scanner(line);
		     String name = sc.next();
		     String value = sc.next();
		     readVariables.put(name, value);
		     sc.close();
		   }
		 } finally {
			 setVariables();
			 it.close();
		 }
	} 

	private void isFileValid() throws IOException {
		System.out.println(readVariables);
		if (!readVariables.keySet().equals(expectedVariables))
		{
			throw new IOException();
		}
	}


	private void setVariables() throws IOException {
		isFileValid();
	}
	
	

}
