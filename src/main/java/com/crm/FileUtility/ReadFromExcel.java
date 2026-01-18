package com.crm.FileUtility;

import java.io.IOException;
import java.io.FileInputStream;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel {
	public static String single(String sheet, int row, int colm) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("D:\\SeleniumSampleData\\demowebshop.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheet);
		String data = sh.getRow(row).getCell(colm).toString();
		return data;

 }
}