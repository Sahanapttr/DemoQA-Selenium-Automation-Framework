
package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DynamicPropertiesPages {

    WebDriver driver;

    By enableButton = By.id("enableAfter");

    public DynamicPropertiesPages(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForButtonToBeEnabled() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(enableButton));
    }

    public boolean isButtonEnabled() {
        return driver.findElement(enableButton).isEnabled();
    }
}
