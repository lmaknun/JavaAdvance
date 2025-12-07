package com.training.day8;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
/*
 * properties file
 * 	-it holds key & value
 * 	1. to read it - need path String
 * 	2. convert the path/file to Object - use FileInputStream
 * 	3. convert the FileInputStream to Properties object
 * 	4. prop.get & pass the key & get the value
 * 	
 */
public class PropertiesFile {
	
	static FileInputStream fis;
	
	public static void main(String[] args) throws IOException {
		//1. path
		//String filepath = "C:\\Users\\lmakn\\OneDrive\\Desktop\\application.properties.txt";
		String filepath ="properties\\application.properties";
		
		//2. convert the path to object
		try {
		 fis = new FileInputStream(filepath);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		//3. Convert this file Object to properties Object
			Properties prop = new Properties();
			prop.load(fis);
			
		//4. Prop have both key & value - HashMap
			//to retrieve the value
			System.out.println(prop.get("username"));
			System.out.println(prop.get("password"));
			System.out.println(prop.get("url"));
			System.out.println(prop.get("test"));
			
	}
}
