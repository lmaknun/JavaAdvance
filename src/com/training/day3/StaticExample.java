package com.training.day3;

public class StaticExample {
	static int a = 10;
	int d = 50;
	public static void staticmethod() {
		System.out.println("This is a static method");
		int b = 15;
		int sum = a+b;
		System.out.println(sum);
	}

	public void nonStaticMethod() {
		System.out.println("This is a non-static method");
		int c = 20;
		int sub = (c-a)+d;
		System.out.println(sub);
		}
	
	public static void main(String[] args) {
		staticmethod();
		StaticExample xy = new StaticExample();
		xy.nonStaticMethod();
		
	}

}
