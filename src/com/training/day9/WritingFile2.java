package com.training.day9;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;


public class WritingFile2 {

	public static void main(String[] args) throws Exception {
//------Writing File
		
		// path of the file
		String filepath = "properties\\WriteFile.txt";
		
		// Create an object of BufferedWriter
		BufferedWriter b_writer = new BufferedWriter(new FileWriter(filepath)); //new FileWriter(filepath) --This creates a FileWriter object.
		
		// Data to be written in file
		String text = "Welcome to Java session! \nJava is a programming language. \nHappy Learning!";
		
		// Write the text to the file
		b_writer.write(text);
	
		// Close the BufferedWriter object
		b_writer.close();

//------Reading File
		
		// Convert into Object FileReader
		FileReader f_reader = new FileReader(filepath);
		
		// Convert the FileReader Object
		BufferedReader b_reader = new BufferedReader(f_reader);
		
		//Reading line by line
		String str;
		while((str = b_reader.readLine())!=null) {
			System.out.println(str);
		}
		b_reader.close();
	}

}
