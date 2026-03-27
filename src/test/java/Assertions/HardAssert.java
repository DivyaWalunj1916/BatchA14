package Assertions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void main() throws InterruptedException {
		String expected_url="https://demowebshop.tricentis.com";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		String actual_url=driver.getCurrentUrl();
		assertEquals(actual_url,expected_url);
		System.out.println("iam in dws");
//		assertNotEquals(actual_url,expected_url);
		System.out.println("iam in dws");
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		excellent.click();
//		assertTrue(excellent.isSelected(),"Excellent radio button is not selected");
		assertFalse(excellent.isSelected(),"Excellent radio button is selected");
		System.out.println("Excellent radio button is not selected");
		

	}

}
