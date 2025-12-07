package com.training.day7;

import java.util.HashSet;


public class HashSetExample {
/* HashSet:
 * Its not an ordered collection
 * it cannot be accessed with Index
 * It will not store the duplicate value
 * It allows only one Null value
 * 
 */
	public static void main(String[] args) {
		//Set setExample = new HashSet();
		//HashSet<String> hs = new HashSet(); //data type is String
		HashSet <Object> hs = new HashSet<Object>();
		hs.add("Varun");
		hs.add("Harideepiga");
		hs.add("Sharada");
		hs.add("Bharathi");
		hs.add("Anshu");
		hs.add("Sharada");
		hs.add(null);
		hs.add(null);
		hs.add(1);

		for(Object name : hs) { // Object because no specific data type
			 System.out.println(name);
		 }
	}

}
