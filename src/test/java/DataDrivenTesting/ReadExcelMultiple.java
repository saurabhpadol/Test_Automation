package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFromExcel;

public class ReadExcelMultiple {

	@Test
	public void main() throws EncryptedDocumentException, IOException {
	    FileInputStream fis=new FileInputStream("D:\\SeleniumSampleData\\demowebshop.xlsx");
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh= wb.getSheet("Sheet1");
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
	System.out.println(str[0][0]);
	System.out.println(str[0][1]);
	System.out.println(str[1][0]);
	System.out.println(str[1][1]);
 }
}