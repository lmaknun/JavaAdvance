package com.training.day2;

import com.training.day3.AccessModifier;

public class AccessModifier3Day3 extends AccessModifier {

	public static void main(String[] args) {
		AccessModifier obj = new AccessModifier(); // parent class
		obj.testcases(); //public 
		//obj.testcases1(); //default -- not accessible 
		//obj.testcases2(); //private -- not accessible 
		//obj.testcases3(); //protected -- not accessible 
		
		AccessModifier3Day3 obj1 = new AccessModifier3Day3();//child class 
		obj1.testcases(); //public
		//obj.testcases1(); //default -- not accessible 
		obj1.testcases3(); //protected -- access for child class in different Pkg 
		//Private won't be able to access
	}

}
