
package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ButtonsPages {

    WebDriver driver;

    // Locators
    By doubleClickButton = By.id("doubleClickBtn");
    By rightClickButton = By.id("rightClickBtn");
    By clickButton = By.xpath("//button[text()='Click Me']");

    // Constructor
    public ButtonsPages(WebDriver driver) {
        this.driver = driver;
    }

    // Double click
    public void doubleClick() {
        org.openqa.selenium.interactions.Actions actions =
                new org.openqa.selenium.interactions.Actions(driver);

        actions.doubleClick(driver.findElement(doubleClickButton)).perform();
    }

    // Right click
    public void rightClick() {
        org.openqa.selenium.interactions.Actions actions =
                new org.openqa.selenium.interactions.Actions(driver);

        actions.contextClick(driver.findElement(rightClickButton)).perform();
    }

    // Single click
    public void singleClick() {
        driver.findElement(clickButton).click();
    }
}
