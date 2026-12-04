
package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebTablesPages {

    WebDriver driver;

    By addButton = By.id("addNewRecordButton");
    By firstName = By.id("firstName");
    By lastName = By.id("lastName");
    By email = By.id("userEmail");
    By age = By.id("age");
    By salary = By.id("salary");
    By department = By.id("department");
    By submitButton = By.id("submit");

    public WebTablesPages(WebDriver driver) {
        this.driver = driver;
    }

    public void addEmployee() {

        driver.findElement(addButton).click();

        driver.findElement(firstName).sendKeys("Sahana");
        driver.findElement(lastName).sendKeys("Pattar");
        driver.findElement(email).sendKeys("sahana@test.com");
        driver.findElement(age).sendKeys("25");
        driver.findElement(salary).sendKeys("30000");
        driver.findElement(department).sendKeys("Testing");

        driver.findElement(submitButton).click();
    }

    public boolean verifyEmployee() {
        return driver.getPageSource().contains("sahana@test.com");
    }
}
