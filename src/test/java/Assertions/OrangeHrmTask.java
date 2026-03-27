package Assertions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class OrangeHrmTask {
	WebDriver driver; 
	
	@BeforeClass
	public void setup() {
    driver=new ChromeDriver();

	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.get("https://opensource-demo.orangehrmlive.com/");
	}

	@Test
	public void testAdminPage() throws InterruptedException{
	
	String expectedUrl = "https://opensource-demo.orangehrmlive.com/";
	Assert.assertTrue(driver.getCurrentUrl().contains("orangehrm"),"URL is not correct");

	driver.findElement(By.xpath("username")).sendKeys("Admin");
	
	driver.findElement(By.xpath("//span[text()='Admin']")).click();
	
	WebElement adminHeader = driver.findElement(By.xpath("//h6[text()='Admin']"));
	Assert.assertTrue(adminHeader.isDisplayed(),"Admin page is not opened");
	
	driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("(//input[@class=oxd-input oxd-input--active'])[2]")).sendKeys("TestUser");

	driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("Test@123");
	
	driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Test@123");

	driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
	
	Assert.assertTrue(driver.getPageSource().contains("Success"),"Data not saved");
	
	}
	@AfterClass
	public void teardown() {
		
		driver.quit();
	}
	}
