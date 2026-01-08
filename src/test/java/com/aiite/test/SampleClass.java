package com.aiite.test;

import java.io.IOException;

import com.googel.basepackage.BaseClass;
import com.googel.basepackage.UtilitiesClass;

public class SampleClass {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
		UtilitiesClass.printDateTime();
		BaseClass.browserLaunch();
		BaseClass.loadUrl(BaseClass.readProperty("Url"));
		
		BaseClass.searchElementByID("user-name").sendKeys(BaseClass.readProperty("Username"));
		BaseClass.searchElementByID("password").sendKeys(BaseClass.readProperty("Password"));
		BaseClass.searchElementByXpath("//input[@value='Login']").click();
		
		//Validation
		Thread.sleep(2000);
		BaseClass.browserClose();
		UtilitiesClass.printDateTime();
	}

}
