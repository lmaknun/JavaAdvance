package com.training.day2;

import java.util.Arrays;

public class ArrayDay2 {

	public static void main(String[] args) {
		int[] a = {1,2,3,4,5,6};
		
		int[] b = new int[5];
		b[0] =1;
		b[1] =2;
		b[2] =3;
		b[3] =4;
		b[4] =5;
		System.out.println(a[2] + ","+ b[4]);
		System.out.println();
		//Access all the data in the Array
		for(int i=0; i<a.length; i++) {
		//for(int i=0; i<=a.length-1; i++) {
			//System.out.println(i);      //012345 print index
			System.out.println(a[i]);   //123456 
		}
		System.out.println();
		
		int[] c = new int[5];
		c[0] =12;
		c[1] =5;
		c[2] =3;
		c[3] =2;
		c[4] =8;
		Arrays.sort(c);
		for(int i=0; i<c.length; i++) {
			//Arrays.sort(c);
			System.out.println(c[i]); 
		}

	}

}
