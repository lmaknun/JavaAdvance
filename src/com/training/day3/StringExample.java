package com.training.day3;

public class StringExample {

	public static void main(String[] args) {
		//Literal way
		String name = "Jnanesh";
		String name1 = "Jnanesh";
		System.out.println(name1.charAt(4));
		System.out.println(name1.compareTo(name)); //0 -- if it is matching
		
		//Object way
		String str1 = new String("Kishore");
		String str2 = str1.concat(" .KH");
		//System.out.println(str1.concat(" .KH")); // Kishore .KH
		System.out.println(str1); // Kishore
		System.out.println(str2); // Kishore .KH
		
		//String is immutable
		
		StringBuffer strbuf = new StringBuffer("John");
		strbuf.append(" Adam");
		System.out.println(strbuf); //John Adam
		
		StringBuilder strb = new StringBuilder("Marry");
		strb.append(" Jones");
		System.out.println(strb); //Marry Jones

	}

}
