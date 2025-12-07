package com.training.day7;

import java.util.TreeSet;

public class TreeSetExample {
/* TreeSet:
 * Its not an ordered collection 
 * it cannot be accessed with Index
 * It will not store the duplicate value
 * It cannot allows Null value
 * Allows ascending orders 
 * 
 */
	public static void main(String[] args) {
		//Set setExample = new HashSet();
		TreeSet<String> ts = new TreeSet<>();
		///TreeSet ts = new TreeSet();
		ts.add("Varun");
		ts.add("Harideepiga");
		ts.add("Sharada");
		ts.add("Bharathi");
		ts.add("Anshu");
		ts.add("Sharada");
		//ts.add(1); //doesn't allow numbers
		//ts.add(null); //doesn't allow null value
			

		//for(Object name : ts) { // Object because no specific data type
		for(String name : ts) {	 
		System.out.println(name);
		 }
	}

}
