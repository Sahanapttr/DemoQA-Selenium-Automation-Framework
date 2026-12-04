
package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RadioButtonPages {

    WebDriver driver;

    // Locators
    By yesRadioButton = By.id("yesRadio");
    By impressiveRadioButton = By.id("impressiveRadio");

    // Constructor
    public RadioButtonPages(WebDriver driver) {
        this.driver = driver;
    }

    // Select Yes
    public void clickYes() {
        driver.findElement(yesRadioButton).click();
    }

    // Select Impressive
    public void clickImpressive() {
        driver.findElement(impressiveRadioButton).click();
    }
}
