package com.crm.FileUtility;

import java.io.IOException;
import java.io.FileInputStream;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadExcelFromMultiple {
	
	public static String[][] multiple(String sheet) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("D:\\SeleniumSampleData\\demowebshop.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheet);
		int row = sh.getPhysicalNumberOfRows();
		int colom = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println(row+"=="+colom);
		String[][]str=new String[row][colom];
		for (int i = 0; i <row; i++)
			{
				for (int j = 0; j <colom; j++)
				{
					str[i][j]= sh.getRow(i).getCell(j).toString();
					}
			}
			return str;
	}
}

