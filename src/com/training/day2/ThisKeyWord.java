package com.training.day2;

public class ThisKeyWord {
	String name;

	public ThisKeyWord(String name) {
		this.name = name;
	}


	public void test() {
		System.out.println(name);
	}
	
	
	public static void main(String[] args) {
		ThisKeyWord a = new ThisKeyWord("Hello");
		a.test();

	}

}
