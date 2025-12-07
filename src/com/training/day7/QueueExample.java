package com.training.day7;

import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
	/*Queue:
	 * 	FIFO - First In First Out
	 * 	peek() - first value - not removing
	 *  poll() - retrieve & remove from queue
	 *  Queue allows duplicate
	 */
	public static void main(String[] args) {

		Queue<String> q = new LinkedList<String>();
		q.add("Varun");
		q.add("Harideepiga");
		q.add("Anshu");
		q.add("Sharada");
		q.add("Bharathi");
		q.add("Anshu");
		q.add("Sharada");
		q.add("Kishore");
		q.add(null);
		System.out.println("Size : " + q.size());

		//	for(Object name: q) {
		//		System.out.println(name);
		//	}
		//Want to change the code but want to get all the data 	
	
		int qsize = q.size();
		for(int i =0; i<qsize; i++) { // it will print all data with poll()
			
		//for(int i =0; i<q.size(); i++) { //size 7
			//System.out.println("Size : " + q.size());
			//System.out.println(q.peek()); // will print Varun 7 time 
			System.out.println(q.poll()); // will print first 4 names with -- i<q.size()
		
			// Printing the top element and removing it from the Queue
		} 

	}
}
