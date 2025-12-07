package com.training.day9;

public class SplitString {

	public static void main(String[] args) {
		String str = "Welcome to Java Training";
		String[] sp = str.split(" "); // splitting by space
		System.out.println(sp[0] + " " + sp[1]);
		
		// taking small limit
		String str1 = "Hello";
        String[] sp1 = str1.split("l", 2);
        for (String a : sp1)
            System.out.println(a);
        
               
        String text = "Java is a programming language";
        // split string from space
        String[] result = text.split(" ");
        for (String str3 : result) {
         System.out.print(str3 + ", ");
          }
    
		

	}

}
