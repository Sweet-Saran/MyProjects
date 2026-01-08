package com.aiite.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ClassA {
	
	public static void main(String[] args) throws IOException {
		File file = new File("C:\\Users\\DELL\\eclipse-workspace\\SeptemberProject2025\\src\\test\\resources\\Credentials\\Details.properties");
		FileInputStream fis = new FileInputStream(file);
		Properties prop = new Properties();
		prop.load(fis);
		
		String property = prop.getProperty("Username2");
		System.out.println(property);
		
	}

}
