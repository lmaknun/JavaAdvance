package com.training.day6;

public class Day6 {
	
	public static void main(String[] args) {
		int [] array = {1,2,4,5,6,};
		try {
			System.out.println(array[7]);
		}catch(Exception e){
			System.out.println(e);
		}
		finally {
			System.out.println("I will execute anyway");
		}
	}

}
