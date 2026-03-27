package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadfromExcel {
@Test
	public void readexcel() throws EncryptedDocumentException, IOException {
			FileInputStream fis = new FileInputStream("C:\\selienium demo\\dwslogin.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			Sheet sh=wb.getSheet("Sheet1");
			String email1=sh.getRow(0).getCell(0).toString();
			System.out.println(email1);
			String pwd1=sh.getRow(0).getCell(1).toString();
			String email2=sh.getRow(0).getCell(0).toString();
			System.out.println(email2);
			String pwd2=sh.getRow(0).getCell(0).toString();
			System.out.println(pwd2);
			String email3=sh.getRow(0).getCell(0).toString();
			System.out.println(email3);
			String pwd3=sh.getRow(0).getCell(0).toString();
			System.out.println(pwd3);
			
	}

}
