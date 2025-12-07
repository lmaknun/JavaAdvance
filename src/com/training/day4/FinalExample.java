package com.training.day4;

/* final - is a key word
 *  
 */
//public final class FinalExample { //cannot inherit the final class 
public class FinalExample {
	public static void main(String[] args) {
		final int  a = 10;
		//a =a+20; // cannot change the value of a 
		int b = a+10; 
		System.out.println(b);
	}	
		//public final void add(int a, int b) cannot override the method in Final2day class because its final
		public void add(int a, int b) { 
			int sum = a+b;
			System.out.println(sum);
		}
		public void add(int a, int b, int c) { //can overload final method
			int sum1 = a+b+c;
			System.out.println(sum1);
		}
	
}
