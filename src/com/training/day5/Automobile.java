package com.training.day5;

public class Automobile implements Tata, Petrol{

	@Override
	public void profit() {
		System.out.println("10%");
		
	}

	@Override
	public void taxpaid() {
		System.out.println("15%");
		
	}
	

}
