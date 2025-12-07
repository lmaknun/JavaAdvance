package com.training.day9;

import java.io.BufferedReader;
import java.io.FileReader;

public class ReadingFile {

	public static void main(String[] args) throws Exception  {
		//1. path of the file
		String filepath = "properties\\FileRead.txt";
		//2. Convert into Object FileReader
		FileReader reader = new FileReader(filepath);
		//3. Convert the FileReader Object
		BufferedReader bufreader = new BufferedReader(reader);
		//System.out.println(bufreader.readLine());
		//4.Reading line by line (pop or peek)
		String str;
		while((str = bufreader.readLine())!=null) {
			System.out.println(str);
		}
		bufreader.close();
	}
	

}
