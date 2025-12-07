package com.training.day9;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class WritingFile {

	public static void main(String[] args) throws Exception {
		//------Writing File		
		String filepath = "properties\\WriteFile.txt";
		String text = "This is a first line of text.\nSeceond line of text.";

		BufferedWriter b_writer = new BufferedWriter(new FileWriter(filepath));
		b_writer.write(text);
		System.out.println("Text successfully written to " + filepath);
		b_writer.close();

		
		//------Reading File
		FileReader reader = new FileReader(filepath);		
		BufferedReader b_reader = new BufferedReader(reader);
		String str;
		while((str = b_reader.readLine())!=null) {
			System.out.println(str);
		}
		b_reader.close();

	}

}
