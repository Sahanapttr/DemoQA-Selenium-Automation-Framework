
package com.demoqa.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.CheckBoxPages;

public class CheckBoxTest extends BaseTest {

    @Test
    public void verifyCheckBox() {

        driver.get("https://demoqa.com/checkbox");

        CheckBoxPages checkBox = new CheckBoxPages(driver);

        // Expand Home
        checkBox.expandHome();

        // Select Home checkbox
        checkBox.clickHomeCheckbox();

        // Get selected result
        String actualResult = driver.findElement(By.id("result")).getText();

        // Verify result
        Assert.assertTrue(actualResult.contains("home"),
                "Home checkbox was not selected!");

        System.out.println("Home checkbox selected successfully!");
    }
}
