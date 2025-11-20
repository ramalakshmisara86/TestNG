package com.flip;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class MobilePurchase {
	@DataProvider(name="mobile")
	public Object[][]mobileName() {
	return new Object[][] {{"realme"}};
	}
	
	static long start;
	static WebDriver driver;
	@BeforeClass
	public static void browserlaunch() {
		System.out.println("browserLaunch");	

		WebDriverManager.chromedriver().setup();
driver = new ChromeDriver();
	
	}
   @AfterClass
    public static void browserQuit() {
	   System.out.println("browserquit");  
   driver.quit();
   }
   @BeforeMethod
   public void startTime() {
    start = System.currentTimeMillis();
    System.out.println("Test Started...");
   }
   @AfterMethod
   public void endTime() {
   long end = System.currentTimeMillis();
   System.out.println("Execution time: " + (end - start) + " ms");
}
   @Parameters("URL")
@Test

public void browser(@Optional("https://www.flipkart.com") String url) {
System.out.println("method 1");
   driver.get(url);
   driver.manage().window().maximize();
   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
   }
   
   @Test(priority = 2,dataProvider="mobile")
   public void login(String url) {
	   try {
		   driver.findElement(By.xpath("//button[contains(text(),'✕')]")).click();
	   	   }catch(Exception e) {
	   		   
	   	   }
	   System.out.println("method 2");
WebElement searchBox = driver.findElement(By.name("q"));
searchBox.sendKeys("realme",Keys.ENTER);
	   
	 }
   @Test(priority = 3)
   public void search() {
	   try {
		   driver.findElement(By.xpath("//button[contains(text(),'✕')]")).click();
	   	   }catch(Exception e) {
	   		   
	   	   }
	     
	   System.out.println("method 3");   
	 }
   @Test(priority = 4,groups="smoke")
   public void getproduct() {
	   System.out.println("method 4");   
	 }
   @Test(priority = 5,groups="smoke")
   public void windowshandling() {
	   System.out.println("method 5");   
	 }
   @Test(priority = 6)
   public void validation() {
	   System.out.println("method 6");   
	 }
}