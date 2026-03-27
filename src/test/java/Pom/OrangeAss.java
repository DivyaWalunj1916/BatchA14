package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.pom.OrangeHrmAllModules;

public class OrangeAss<OrangeHrmAllModules> {

    @Test
    public void testAllModules() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");

        OrangeHrmAllModules obj = new OrangeHrmAllModules(driver);
        obj.login("Admin", "admin123");
        Thread.sleep(3000);

    
        Assert.assertTrue(obj.isDashboardDisplayed(), "Dashboard not displayed");

    
        obj.openAdmin();
        Thread.sleep(2000);
        obj.addUser("TestUser");
        Thread.sleep(2000);

       
        obj.addEmployee("John", "Doe");
        Thread.sleep(2000);

      
        obj.applyLeave();
        Thread.sleep(2000);

       
        obj.logout();
        Thread.sleep(2000);

        driver.quit();
    }
}
