package com.training.day8;

import java.util.TreeMap;

/*
 * Map 
 * 	- Key & Value Pair
 * 	- If you want to retrieve the value, you need the key
 *  - Key should be unique, it can have duplicate value
 * 	- cannot retrieve the previous data with same key 
 * 	- Map is not a ordered collection - it won't maintain insertion order
 * 	- Both key and value can be heterogeneous 
 * 
 */
public class MapExample2_HashMap {
	public static void main(String[] args) {
	TreeMap<Object, Object>  hm = new TreeMap<>();
		hm.put("100", "Varun");
		hm.put(101, "Bharathi");
		hm.put("103", "Anshu");
		hm.put("104", "Anshu");
		hm.put("105", "Sharada");
		hm.put(106, "Kishore");
		hm.put(106, "Jnanesh");
		hm.put(107, null);
		System.out.println(hm.get(107));
		System.out.println();
		
		for(Object key:hm.keySet()) {
			System.out.println(key);
		}
		System.out.println();
		
		for(Object value:hm.values()) {
			System.out.println(value);
		}
		System.out.println();
		
		for(Object keyvalue:hm.entrySet()) {
			System.out.println(keyvalue);
		}
		
	}
}
