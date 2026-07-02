package com.ExcelOperations;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelOperationsExample {

	public static void main(String[] args) throws IOException {
		
		// Identify the excel in the system
		
		FileInputStream excelTestDataFile=new FileInputStream("C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\src\\com\\ExcelOperations\\TestData.xlsx");
		
		//Identify the workbook in the excel
		XSSFWorkbook excelWorkbook=new XSSFWorkbook(excelTestDataFile);
		
		//Identify the sheets in the workbook
		XSSFSheet workbookSheet=excelWorkbook.getSheet("Sheet1");
		
		//Identify the rows in the sheet
		XSSFRow sheetOfRow=workbookSheet.getRow(7);
		
		//Identify the columns in the row
		XSSFCell rowOfCell=sheetOfRow.getCell(4);
		
		String testData=rowOfCell.getStringCellValue();
		System.out.println(testData);

	}

}
