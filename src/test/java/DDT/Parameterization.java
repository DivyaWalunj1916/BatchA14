package DDT;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterization {
      public static WebDriver driver;
@Parameters("browser")
@Test
public void main(String browser)  {
	 if(browser.equalsIgnoreCase(browser)) {
		driver=new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("edge")) {
		driver=new EdgeDriver();
	}
	else if(browser.equalsIgnoreCase("firfox")) {
		driver=new FirefoxDriver();
	}
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/computers");
	driver.findElement(By.className("icon-login")).click();
	driver.findElement(By.id("Email")).sendKeys("divyawalunj12@gmail.com");
	driver.findElement(By.name("Password")).sendKeys("Divya29");
	driver.findElement(By.cssSelector("buton-1.login")).click();
}
}
