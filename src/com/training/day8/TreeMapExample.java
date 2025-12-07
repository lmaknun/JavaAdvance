package com.training.day8;

import java.util.TreeMap;

/* TreeMap:
 * Its an not an ordered collection 
 * It stores the duplicate values
 * It will not store the duplicate keys
 * It cannot allows Null key
 * Its a sorted order 
 * 
 */
public class TreeMapExample {

	public static void main(String[] args) {
		
		TreeMap<Object, Object>  tm = new TreeMap<>();
		
		tm.put(101, "Bharathi");
		tm.put(103, "Anshu");
		tm.put(104, "Anshu");
		tm.put(100, "Varun");
		tm.put(105, "Sharada");
		tm.put(106, "Kishore");
		tm.put(106, "Jnanesh");
		tm.put(107, null);
		tm.put(105, null);
		System.out.println(tm.get(107));
		System.out.println();
//		
//		for(Object key:tm.keySet()) {
//			System.out.println(key);
//		}
//		System.out.println();
//		
//		for(Object value:tm.values()) {
//			System.out.println(value);
//		}
//		System.out.println();
		
		for(Object keyvalue:tm.entrySet()) {
			System.out.println(keyvalue);
		}
		

	}

}
