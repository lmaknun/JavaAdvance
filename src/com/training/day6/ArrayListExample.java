package com.training.day6;

import java.util.ArrayList;
/*ArrayList:
 * 	List:
 * 	- Is an Interface
 * 	- It's an ordered collection
 * 	- Holds duplicate value
 * 	- Contain NUll value
 * 	- Can access by Index  
 * 
 */

public class ArrayListExample {

	public static void main(String[] args) {
		ArrayList <String>lst1 = new ArrayList<String>(); // can store only String 
		lst1.add("Hello");
		
		ArrayList <Object> lst = new ArrayList<Object>(); // can store any type of data
		lst.add("Varun");
		lst.add(1);
		lst.add(10.4);
		lst.add("Harideepiga");
		lst.add("Sharada");
		lst.add("Bharathi");
		lst.add("Anshu");
		lst.add("Sharada");
		lst.add(null);
		 //System.out.println(lst.size());
		 
//	   for(int i=0;i<lst.size(); i++ ) {
//		   System.out.println(lst.get(i));
//	   }
		 
		 for(Object name : lst) { // Object because no specific data type
			 System.out.println(name);
		 }
		 for(String name1 : lst1) { //String given data type
			 System.out.println(name1);
		 }
		 
	}

}
