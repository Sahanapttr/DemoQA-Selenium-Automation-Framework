package com.demoqa.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	protected WebDriver driver;
	protected WebDriverWait wait;
	
	@BeforeMethod
	public void setUp() {
		
		//ChromeDriver Download
		WebDriverManager.chromedriver().setup();
		
		//Launch Chrome Browser
		driver = new ChromeDriver();
		
		//maximize browser window
		driver.manage().window().maximize();
		
		//Open DemoQA Website
		driver.get("https://demoqa.com/");
		
	}
	
	@AfterMethod
	public void closeBrowser() {
		
		//Close browser after test execution
		if(driver != null) {
			driver.quit();
		}
	}

}
