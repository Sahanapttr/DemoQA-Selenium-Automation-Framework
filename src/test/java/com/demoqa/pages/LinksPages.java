
package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LinksPages {

    WebDriver driver;

    By homeLink = By.id("simpleLink");

    public LinksPages(WebDriver driver) {
        this.driver = driver;
    }

    public void clickHome() {
        driver.findElement(homeLink).click();
    }
}
