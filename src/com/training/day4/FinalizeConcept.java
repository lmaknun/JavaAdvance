package com.training.day4;

public class FinalizeConcept {

	public static void main(String[] args) {
		FinalizeConcept fin = new FinalizeConcept();
		fin = null;
		System.gc();
	}

	public void finalize() {
		System.out.println("Calling before GC");
	}
}
