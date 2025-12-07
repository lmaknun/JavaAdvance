package com.training.day5;

public class AbstractExample {
	
	static Reliance rel;
	static Parent par;
	static Tata tata;
	public static void main(String[] args) {
		
		
		//Reliance rel = new Reliance();//Can't make an object of Abstract class
	
		//Reliance rel = new Telecom();
//		rel.corevalues();
//		rel.profit();
//		rel.taxpaid();
		
//		Reliance rel = new Retail();
//		rel.corevalues();
//		rel.profit();
//		rel.taxpaid();
		
//***** OR *************
			
		rel = new Retail();
		rel.corevalues();
		rel.profit();
		rel.taxpaid();
		
//		Parent par = new Parent();
//		par.gotoTemple();
//***** OR *************
		par = new Kid1();
		par.gotoTemple();
		par.gotoGym();
		
		par = new Kid2();
		par.gotoTemple();
		par.gotoGym();
		
		tata = new Automobile();
		tata.profit();
		tata.taxpaid();
		
		
	}
	
}
