
package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckBoxPages {

    WebDriver driver;

    // Locators
    By homeExpand = By.cssSelector("span.rc-tree-switcher");
    By homeCheckbox = By.xpath("/html/body/div/div/div/div/div[2]/div[1]/div/div[3]/div/div/div/div[1]/span[3]");

    // Constructor
    public CheckBoxPages(WebDriver driver) {
        this.driver = driver;
    }

    // Expand Home
    public void expandHome() {
        driver.findElement(homeExpand).click();
    }

    // Select Home checkbox
    public void clickHomeCheckbox() {
        driver.findElement(homeCheckbox).click();
    }
}
