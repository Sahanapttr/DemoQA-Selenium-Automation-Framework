package com.demoqa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoqa.base.BaseTest;

public class HomePageTest  extends BaseTest{
	
	@Test
	public void verifyHomePage() {
		
		String actualTitle = driver.getTitle();
		System.out.println("Page Title: "+actualTitle);
		
		Assert.assertEquals(
			actualTitle,
			"demosite",
			"Homepage title does not match !"
				);
		
	}
	

}
