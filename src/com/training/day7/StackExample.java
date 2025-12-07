package com.training.day7;

import java.util.Stack;

public class StackExample {
/* Stack:
 * 	FILO - First In Last Out
 * 	peek() - first value - not removing
 * 	pop() - retrieve & remove from stack
 *  Stack allows duplicate
 * 
 * 
 */
	public static void main(String[] args) {
		
		Stack<String> s = new Stack<String>();
		s.add("Harideepiga");
		s.add("Sharada");
		s.add("Bharathi");
		s.add("Anshu");
		s.add("Sharada");
		s.add("Anshu");
		s.add("Kishore");
		s.add(null);
		int ssize = s.size();
		for(int i =0; i<ssize; i++) {	
		//for(int i =0; i<s.size(); i++) { 
			//System.out.println(s.peek()); // will print Kishore 7 time
			System.out.println(s.pop()); //Will print from the bottom to top element 
		}
	}

}
