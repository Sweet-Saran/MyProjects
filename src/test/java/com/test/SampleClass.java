package com.test;

import java.io.IOException;

import com.googel.basepackage.BaseClass;

public class SampleClass {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		BaseClass.browserLaunch();
		BaseClass.loadUrl(BaseClass.readProperty("MavenUrl"));
		
		Thread.sleep(2000);
		BaseClass.browserClose();
	}

}
