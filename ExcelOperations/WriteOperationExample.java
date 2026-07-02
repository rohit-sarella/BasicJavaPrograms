package com.ExcelOperations;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteOperationExample {

	public static void main(String[] args) throws IOException {
		// Identify the excel in the system
		
		FileInputStream excelTestDataFile=new FileInputStream("C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\src\\com\\ExcelOperations\\TestData.xlsx");
				
		//Identify the workbook in the excel
		XSSFWorkbook excelWorkbook=new XSSFWorkbook(excelTestDataFile);
		
		XSSFSheet workbookSheet=excelWorkbook.createSheet("Java");
		
		XSSFRow sheetOfRow=workbookSheet.createRow(8);
		
		XSSFCell rowOfCell=sheetOfRow.createCell(9);
		
		rowOfCell.setCellValue("Automation");
		
		FileOutputStream saveExcelTestDataFile=new FileOutputStream("C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\src\\com\\ExcelOperations\\TestData.xlsx");
		excelWorkbook.write(saveExcelTestDataFile);

	}

}
