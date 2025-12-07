package com.training.day8;

import java.util.HashMap;

/*
 * Map 
 * 	- Key & Value Pair
 * 	- If you want to retrieve the value you need the key
 *  - Key should be unique it can have duplicate value
 * 	- cannot retrieve the previous data with same key 
 * 	- Map is not a ordered collection - it won't maintain insertion order
 */
public class MapExample_HashMap {
	public static void main(String[] args) {
		HashMap <Integer, String> hm = new HashMap<Integer, String>();
		
		hm.put(101, "Bharathi");
		hm.put(102, "Anshu");
		hm.put(103, "Anshu");
		hm.put(100, "Varun");
		hm.put(104, "Sharada");
		hm.put(105, "Jnanesh");
		hm.put(106, "Kishore");
		hm.put(106, "Jnanesh");
		hm.put(null, "Haradeepiga");
		hm.put(null, null);
		System.out.println(hm.get(null));
		
		for(Integer key:hm.keySet()) {
			System.out.println(key);
		}
		
	}
}
