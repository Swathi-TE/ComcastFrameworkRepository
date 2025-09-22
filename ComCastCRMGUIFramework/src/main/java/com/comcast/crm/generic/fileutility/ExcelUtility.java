package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility
{
public String getDataFromExcel(String sheetName, int rowNum, int celNum) throws Throwable
{
	FileInputStream fis=new FileInputStream("./testData/Book2.xlsx");
	Workbook book = WorkbookFactory.create(fis);
	String data = book.getSheet(sheetName).getRow(rowNum).getCell(celNum).getStringCellValue();
	return data;
}

public int getRowcount(String sheetName) throws Throwable
{
	FileInputStream fis=new FileInputStream("./testData/Book2.xlsx");
	Workbook book = WorkbookFactory.create(fis);
	int rowCount=book.getSheet(sheetName).getLastRowNum();
	return rowCount;
}

public void setDataIntoExcel(String sheetName, int rowNum, int celNum, String data) throws Throwable, IOException
{
	FileInputStream fis=new FileInputStream("./testData/Book2.xlsx");
	Workbook book = WorkbookFactory.create(fis);
	book.getSheet(sheetName).createRow(rowNum).createCell(celNum).setCellValue(data);
	
	FileOutputStream fos=new FileOutputStream("./testData/Book2.xlsx");
	book.write(fos);
	book.close();
	fis.close();
	fos.close();
}
}
