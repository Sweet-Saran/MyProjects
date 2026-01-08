package com.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWrite {
	
	public static void main(String[] args) {
		try {
			File file = new File("C:\\Users\\DELL\\Desktop\\Test.xlsx");
			FileInputStream fis =new FileInputStream(file);
			Workbook wk = new XSSFWorkbook(fis);
			
			Sheet sheet = wk.createSheet("Demo");
			Row row = sheet.createRow(3);
			Cell cell = row.createCell(4);
			
			cell.setCellValue("AiiTE");
			
			FileOutputStream fos = new FileOutputStream(file);
			wk.write(fos);
			wk.close();
			
			System.out.println("completed");
			
		} catch (Exception e) {
			System.out.println(e);
		}
		
		
	}

}
