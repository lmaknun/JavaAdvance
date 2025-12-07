package com.training.day7;

import java.util.LinkedHashSet;

public class LinkedHashSetExample {
	/* LinkedHashSet:
	 * Its an ordered collection
	 * It will not store the duplicate value
	 * It allows only one Null value
	 * 
	 */
	public static void main(String[] args) {
		//Set setExample = new HashSet();
		//HashSet<String> hs = new HashSet(); //data type is String
		LinkedHashSet <Object> lhs = new LinkedHashSet<Object>();
		lhs.add("Varun");
		lhs.add("Harideepiga");
		lhs.add("Sharada");
		lhs.add("Bharathi");
		lhs.add("Anshu");
		lhs.add("Sharada");
		lhs.add(null);
		lhs.add(1);

		for(Object name : lhs) { // Object because no specific data type
			 System.out.println(name);
		 }
	}	

}
