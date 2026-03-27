package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderForLoop {
	public class DataProviderAndDDT {
		@DataProvider(name="dwsLogin")
		public Object[][] sender() throws EncryptedDocumentException, IOException  {
		    Object [][]obj=new Object[3][2];
			FileInputStream fis = new FileInputStream("C:\\selienium demo\\dwsLogin.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			 Sheet sh = wb.getSheet("Sheet1");
			 int row=sh.getPhysicalNumberOfRows();
			 int colom=sh.getRow(0).getPhysicalNumberOfCells();
			 System.out.println(row+"==="+colom);
			 Object[][]obj1=new Object[row][colom];
			 for (int i = 0; i <row; i++) {
				 for (int j = 0; j<colom; j++) {
					 obj1[i][j]=sh.getRow(i).getCell(j).toString();
				 }
			 }
			return obj1;
		}
		@Test(dataProvider="dwsLogin")
		public void reciever(String username,String Password)throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    	driver.get("https://demowebshop.tricentis.com/");
	    	driver.findElement(By.className("icon-login")).click();
	    	driver.findElement(By.id("Email")).sendKeys(username);
	    	driver.findElement(By.name("password")).sendKeys(Password);
	    	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	        Thread.sleep(3000);
	        driver.close();
		}
	}
}
