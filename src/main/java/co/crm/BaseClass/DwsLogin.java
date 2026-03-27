package co.crm.BaseClass;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class DwsLogin {
	public static ChromeDriver driver=null;
	@BeforeClass
  public static void preCondition() throws InterruptedException {
	  driver=new ChromeDriver();
	  driver.manage().window().maximize();
	  Thread.sleep(1000);
	  driver.get("");
  }
	@BeforeMethod
   public static void login() {
	   driver.findElement(By.className("icon-login")).click();
	   driver.findElement(By.id("Email")).sendKeys("admin02@gmail.com");
	   driver.findElement(By.name("password")).sendKeys("Admin02");
	   driver.findElement(By.cssSelector(".button-1.login-button")).click();
   }
	@AfterMethod
	public static void logout() {
		driver.findElement(By.linkText("Log out")).click();
	}
	@AfterClass
	public static void postCondition() {
		driver.close();
	}
}
