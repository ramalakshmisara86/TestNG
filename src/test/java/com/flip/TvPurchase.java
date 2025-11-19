package com.flip;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TvPurchase {
		
		static long start;
		
		@BeforeClass
		public static void browserlaunch() {
			System.out.println("browserLaunch");	
			}
	   @AfterClass
	    public static void browserQuit() {
		   System.out.println("browserquit");  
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
	   @Test(priority = 1)
	   public void login() {
		   System.out.println("method 1");   
		 }
	   @Test(priority = 2)
	   public void search() {
		   System.out.println("method 2");   
		 }
	   @Test(priority = 3)
	   public void getproduct() {
		   System.out.println("method 3");   
		 }
	   @Test(priority = 4)
	   public void windowshandling() {
		   System.out.println("method 4");   
		 }
	   @Test(priority = 5)
	   public void validation() {
		   System.out.println("method 5");   
		 }
	}

