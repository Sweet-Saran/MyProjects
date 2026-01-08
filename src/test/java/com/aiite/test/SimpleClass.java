package com.aiite.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.googel.basepackage.BaseClass;

public class SimpleClass {
	
	public static void main(String[] args) {
		
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://mvnrepository.com/");
//		driver.close();
		
		try {
			BaseClass.browserLaunch();
//			BaseClass.loadUrl("https://mvnrepository.com/");
			BaseClass.loadUrl(BaseClass.readProperty("MavenUrl"));
			BaseClass.browserClose();
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
