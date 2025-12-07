package com.training.day4;

public class Final2Day4 extends FinalExample {

	public static void main(String[] args) {
		Final2Day4 day = new Final2Day4();
		day.add(2, 4); // 16
		day.add(2, 3, 4);

	}
	public void add(int a, int b) { //overriding the method from FinalExample class
		int sum = a+b+10;		
		System.out.println(sum);
	}

}
