package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class RealTimeProperties {
	public static WebDriver driver;
	@Test
	public void login() throws InterruptedException,IOException {  
	Properties prop=new Properties();
	FileInputStream Fis = new FileInputStream("");
	prop.load(Fis);
	String browser=prop.getProperty("browser");
	String url=prop.getProperty("url");
	String username=prop.getProperty("username");
	String password=prop.getProperty("password");

     if(browser.equalsIgnoreCase("chrome")){
      driver=new ChromeDriver();    
      
     }
     else if(browser.equalsIgnoreCase("edge")) {
    	 driver=new EdgeDriver();
    	 
     }
     else if(browser.equalsIgnoreCase("firefox")) {
    	 driver=new FirefoxDriver();

	}
     else {
    	 driver=new ChromeDriver();
     }
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
     Thread.sleep(1000);
     driver.get(url);
 	 driver.findElement(By.className("icon-login")).click();
 	 driver.findElement(By.id("Email")).sendKeys(username);
 	 driver.findElement(By.name("password")).sendKeys(password);
 	 driver.findElement(By.cssSelector(".button-1.login-button")).click();
 	 Thread.sleep(3000);
 	 driver.close();

}
}