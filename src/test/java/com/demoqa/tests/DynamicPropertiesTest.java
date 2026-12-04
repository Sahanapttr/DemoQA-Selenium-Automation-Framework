
package com.demoqa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.DynamicPropertiesPages;

public class DynamicPropertiesTest extends BaseTest {

    @Test
    public void verifyDynamicProperties() {

        driver.get("https://demoqa.com/dynamic-properties");

        DynamicPropertiesPages page = new DynamicPropertiesPages(driver);

        page.waitForButtonToBeEnabled();

        Assert.assertTrue(page.isButtonEnabled(),
                "Button is not enabled!");

        System.out.println("Button became enabled successfully!");
    }
}
