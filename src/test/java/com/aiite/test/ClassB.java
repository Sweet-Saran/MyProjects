package com.aiite.test;

import java.io.IOException;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.googel.basepackage.BaseClass;

public class ClassB {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://adactinhotelapp.com/index.php");
		
		//login
		driver.findElement(By.id("username")).sendKeys("James0712");
		driver.findElement(By.id("password")).sendKeys("Awe#1234!");
		driver.findElement(By.id("login")).click();
		//validation
		String userProfile = driver.findElement(By.id("username_show")).getDomAttribute("value");
		System.out.println(userProfile);
		
		//searchHotel
		driver.findElement(By.xpath("//select[@id='location']")).sendKeys("London");
		driver.findElement(By.xpath("//select[@id='hotels']")).sendKeys("Hotel Sunshine");
		driver.findElement(By.xpath("//select[@id='room_type']")).sendKeys("Deluxe");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		
		//selectHotel
		driver.findElement(By.id("radiobutton_0")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		//Book Hotel
		driver.findElement(By.id("first_name")).sendKeys("Test");
		driver.findElement(By.id("last_name")).sendKeys("User");
		driver.findElement(By.id("address")).sendKeys(BaseClass.readValue(0, 1));
		driver.findElement(By.id("cc_num")).sendKeys("5555555555554444");
		driver.findElement(By.id("cc_type")).sendKeys("Master Card");
		driver.findElement(By.id("cc_exp_month")).sendKeys("April");
		driver.findElement(By.id("cc_exp_year")).sendKeys("2027");
		driver.findElement(By.id("cc_cvv")).sendKeys("123");
		Thread.sleep(3000);
		driver.findElement(By.id("book_now")).click();
		Thread.sleep(10000);  //apply explicit wait until order confirm displayed
		
		
		//BookingConfirm
		@Nullable
		String orderID = driver.findElement(By.id("order_no")).getDomAttribute("value");
		System.out.println(orderID);
		
		Thread.sleep(3000);
		driver.close();
		
	}

}
