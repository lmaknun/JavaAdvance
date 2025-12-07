package com.training.day3;

public class AccessModifier2 {

	public static void main(String[] args) {
		AccessModifier obj = new AccessModifier();
		obj.testcases(); //public
		obj.testcases1(); //default
		//obj.testcases2(); //private-- not accessible 
		obj.testcases3(); //protected
		
		
	}

}
