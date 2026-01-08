package com.google.pageexecution;

import java.io.IOException;

import javax.annotation.Nullable;

import com.googel.basepackage.BaseClass;
import com.google.pagefactory.AdactinPage;

public class AdactinPageExecution {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
		BaseClass.browserLaunch();
		BaseClass.loadUrl(BaseClass.readProperty("AdactinUrl"));
		
		//login
		AdactinPage ap = new AdactinPage();
		BaseClass.searchElementByID(ap.userName).sendKeys(BaseClass.readProperty("Username"));
		BaseClass.searchElementByID(ap.passWord).sendKeys(BaseClass.readProperty("Password"));
		BaseClass.searchElementByID(ap.loginBtn).click();
		//validation
		String userProfile = BaseClass.searchElementByID(ap.userProfile).getDomAttribute("value");
		System.out.println(userProfile);
		
		//searchHotel
//		BaseClass.searchElementByXpath(ap.location).sendKeys("London");
		BaseClass.handleSelect(BaseClass.searchElementByXpath(ap.location), BaseClass.readValue(2, 1));
		BaseClass.searchElementByXpath(ap.hotel).sendKeys("Hotel Sunshine");
		BaseClass.searchElementByXpath(ap.roomType).sendKeys("Deluxe");
		BaseClass.searchElementByXpath(ap.searchHotelBtn).click();
		Thread.sleep(3000);
		
		//selectHotel
		BaseClass.searchElementByID("radiobutton_0").click();
		BaseClass.searchElementByXpath("//input[@value='Continue']").click();
		
		//Book Hotel
		BaseClass.searchElementByID("first_name").sendKeys("Test");
		BaseClass.searchElementByID("last_name").sendKeys("User");
		BaseClass.searchElementByID("address").sendKeys(BaseClass.readValue(0, 1));
		BaseClass.searchElementByID("cc_num").sendKeys("5555555555554444");
		BaseClass.searchElementByID("cc_type").sendKeys("Master Card");
		
		BaseClass.searchElementByID("cc_exp_month").sendKeys("April");
		BaseClass.searchElementByID("cc_exp_year").sendKeys("2027");
		BaseClass.searchElementByID("cc_cvv").sendKeys("123");
		
		Thread.sleep(3000);
		BaseClass.searchElementByID("book_now").click();
		Thread.sleep(10000);  //apply explicit wait until order confirm displayed
		
		
		//BookingConfirm
		@Nullable
		String orderID = BaseClass.searchElementByID("order_no").getDomAttribute("value");
		System.out.println(orderID);
		
		Thread.sleep(3000);
		BaseClass.searchElementByID("logout").click();
		BaseClass.browserClose();
	}

}
