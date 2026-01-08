package com.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead {
	
	public static void main(String[] args) throws IOException {
		File file = new File("C:\\Users\\DELL\\Desktop\\Test.xlsx");
		FileInputStream fis = new FileInputStream(file);
		Workbook wk = new XSSFWorkbook(fis);
		
		Sheet sheet = wk.getSheet("Sheet1");
		int rows = sheet.getPhysicalNumberOfRows();
		for(int i=0; i<rows; i++) {
			Row row = sheet.getRow(i);
			int cells = row.getPhysicalNumberOfCells();
			for(int j=0; j<cells; j++) {
				Cell cell = row.getCell(j);
//				System.out.println(cell);
				CellType cellType = cell.getCellType();
				if(cellType==CellType.STRING) {
					String stringCellValue = cell.getStringCellValue();
					System.out.println(stringCellValue);
				}
				else if(cellType==CellType.NUMERIC) {
					if(DateUtil.isCellDateFormatted(cell)) {
						Date dateCellValue = cell.getDateCellValue();
						SimpleDateFormat sf = new SimpleDateFormat("dd-MM-yyyy");
						String format = sf.format(dateCellValue);
						System.out.println(format);
					}
					else {
						double numericCellValue = cell.getNumericCellValue();
						System.out.println(numericCellValue);
					}
				}
				
			}
		}
		
		wk.close();		
	}

}
