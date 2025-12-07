package com.training.day2;

public class WrapperBoxing {

	public static void main(String[] args) {
		int i = 10;
		//Integer j = 10; 
		//System.out.println(j.doubleValue());
		//convert the primitive data type to Wrapper class
		Integer obj = i; // ---Boxing
		//Integer obj1 = new Integer(i);
		System.out.println(i);
		System.out.println(obj);
	}

}
