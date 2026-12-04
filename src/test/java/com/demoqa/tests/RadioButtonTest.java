
package com.demoqa.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.RadioButtonPages;

public class RadioButtonTest extends BaseTest {

    @Test
    public void verifyRadioButtons() {

        driver.get("https://demoqa.com/radio-button");

        RadioButtonPages radio = new RadioButtonPages(driver);

        // Select Yes
        radio.clickYes();

        String yesResult = driver.findElement(By.className("text-success")).getText();

        Assert.assertEquals(yesResult, "Yes");

        System.out.println("Yes radio button selected successfully!");

        // Select Impressive
        radio.clickImpressive();

        String impressiveResult = driver.findElement(By.className("text-success")).getText();

        Assert.assertEquals(impressiveResult, "Impressive");

        System.out.println("Impressive radio button selected successfully!");
    }
}
