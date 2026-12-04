
package com.demoqa.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.ButtonsPages;

public class ButtonsTest extends BaseTest {

    @Test
    public void verifyButtons() {

        driver.get("https://demoqa.com/buttons");

        ButtonsPages buttons = new ButtonsPages(driver);

        // Double click
        buttons.doubleClick();

        String doubleClickMessage =
                driver.findElement(By.id("doubleClickMessage")).getText();

        Assert.assertEquals(doubleClickMessage, "You have done a double click");

        System.out.println("Double click successful!");

        // Right click
        buttons.rightClick();

        String rightClickMessage =
                driver.findElement(By.id("rightClickMessage")).getText();

        Assert.assertEquals(rightClickMessage, "You have done a right click");

        System.out.println("Right click successful!");

        // Single click
        buttons.singleClick();

        String clickMessage =
                driver.findElement(By.id("dynamicClickMessage")).getText();

        Assert.assertEquals(clickMessage, "You have done a dynamic click");

        System.out.println("Single click successful!");
    }
}
