package DDT;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

public class DifferentData {
    @DataProvider(name="Dwslogin")
	public Object [][] sender(){
     Object[][]obj=new Object[3][2];
    obj[0][0]="admin01gmail.com";
    obj[0][1]="admin01";
    obj[1][0]="admin02gmail.com";
    obj[1][1]="admin02";
    obj[2][0]="admin03gmail.com";
    obj[2][1]="admin03";
    return obj;
    }
    
    public void reciever(String username,String password) throws InterruptedException {
    	WebDriver driver =new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://demowebshop.tricentis.com/");
    	driver.findElement(By.className("icon-login")).click();
    	driver.findElement(By.id("Email")).sendKeys(username);
    	driver.findElement(By.name("password")).sendKeys(password);
    	driver.findElement(By.cssSelector(".button-1.login-button")).click();
    	Thread.sleep(3000);
    	driver.close();
    }


    	
    
}
