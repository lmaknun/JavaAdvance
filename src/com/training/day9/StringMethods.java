package com.training.day9;

public class StringMethods {

	public static void main(String[] args) {
		String strTest = "Hello Welcome to Java Training";
		
		System.out.println(strTest.length());
		System.out.println(strTest.isEmpty());
		System.out.println(strTest.toUpperCase());
		System.out.println(strTest);
		System.out.println(strTest.toLowerCase());
		System.out.println(strTest.contains("Jnanesh"));
		System.out.println(strTest.contains("Java"));
		System.out.println(strTest.equals("Hello Welcome to Java Training"));
		System.out.println(strTest.equalsIgnoreCase("Hello Welcome to JAva Training"));
		System.out.println(strTest.startsWith(" Hello"));
		System.out.println(strTest.endsWith("Training"));
		System.out.println(strTest.charAt(6));
		System.out.println(strTest.substring(6,13));
		System.out.println(strTest.replace("Java", "Jnanesh"));
		
	
	}

}
