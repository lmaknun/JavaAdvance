package com.training.day3;

public class AccessModifier {

	public static void main(String[] args) {
		AccessModifier obj = new AccessModifier();
		obj.testcases();
		obj.testcases1();
		obj.testcases2();
		obj.testcases3();

	}

	public void testcases() {
		System.out.println("public");
	}
	void testcases1() {
		System.out.println("default");
	}
	private void testcases2() {
		System.out.println("private");	
	}
	protected void testcases3() {
		System.out.println("protected");
	}
	
	
		
}
