package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TextBoxPages {
	WebDriver driver;
	
	public TextBoxPages(WebDriver driver) {
		this.driver=driver;
	}
	 // Locators
    By fullName = By.id("userName");
    By email = By.id("userEmail");
    By currentAddress = By.id("currentAddress");
    By permanentAddress = By.id("permanentAddress");
    By submitButton = By.id("submit");

    // Methods to enter form details
    public void enterFullName(String name) {
        driver.findElement(fullName).sendKeys(name);
    }

    public void enterEmail(String mail) {
        driver.findElement(email).sendKeys(mail);
    }

    public void enterCurrentAddress(String address) {
        driver.findElement(currentAddress).sendKeys(address);
    }

    public void enterPermanentAddress(String address) {
        driver.findElement(permanentAddress).sendKeys(address);
    }

    public void clickSubmit() {

        WebElement button = driver.findElement(submitButton);

        // Scroll the page upwards
        ((JavascriptExecutor) driver).executeScript(
                "window.scrollBy(0, -300);");

        // Scroll the button into view
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", button);

        // Click using JavaScript
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", button);
    }
    //get the submitted values
    public String getOutput(String id) {
        return driver.findElement(By.cssSelector("#output #" + id)).getText();
    }
}
