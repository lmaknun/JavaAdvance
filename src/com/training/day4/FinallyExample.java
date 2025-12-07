package com.training.day4;

public class FinallyExample {

	public static void main(String[] args) {

			int [] array  = new int[5];
			array[0] = 1;
			array[1] = 2;
			array[2] = 3;
			array[3] = 4;
			array[4] = 5;
			
			try {
				System.out.println(array[5]);	
			} catch(Exception e) {
			
				System.out.println(e);
			}finally {
				 System.out.println(
			                "finally : i execute always.");
			}
			
						
	}

}
