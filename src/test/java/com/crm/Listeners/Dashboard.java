package com.crm.Listeners;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Dashboard {
@Test(priority = 0)
public void main1() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.chennaisuperkings.com/");
	driver.close();
	System.out.println("Iam main1");
	fail();
}
@Test(priority = 1)
public void main2() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("");
	driver.close();
	System.out.println("Iam main2");
	fail();
}
@Test(priority = 3)
public void main3() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("");
	driver.close();
	System.out.println("Iam main3");
	fail();
}
}
