package com.googel.basepackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {
	
	public static WebDriver driver;
	
	public static void browserLaunch(){
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	public static void loadUrl(String url){
//		WebDriver driver = new ChromeDriver();
		driver.get(url);
	}
	
	public static void browserClose() {
		driver.close();
	}
	
	public static WebElement searchElementByID(String id){
		WebElement element = driver.findElement(By.id(id));
		return element;
	}
	
	public static WebElement searchElementByXpath(String xpath){
		WebElement element = driver.findElement(By.xpath(xpath));
		return element;
	}
	
	public static String readProperty(String key) throws IOException{
		File file = new File("C:\\Users\\DELL\\eclipse-workspace\\SeptemberProject2025\\src\\test\\resources\\Credentials\\Details.properties");
		FileInputStream fis = new FileInputStream(file);
		Properties prop = new Properties();
		prop.load(fis);
		
		String property = prop.getProperty(key);
		return property;
	}
	
	public static String readValue(int rowNo, int cellNo) throws IOException {
		File file = new File("C:\\Users\\DELL\\Desktop\\Test.xlsx");
		FileInputStream fis = new FileInputStream(file);
		Workbook wk = new XSSFWorkbook(fis);
		
		Sheet sheet = wk.getSheet("Sheet2");
		Row row = sheet.getRow(rowNo);
		Cell cell = row.getCell(cellNo);
		
		String stringCellValue = cell.getStringCellValue();
		return stringCellValue;
	}
	
	public static void handleSelect(WebElement element, String value){
		Select select = new Select(element);
		select.selectByValue(value);
	}

}
