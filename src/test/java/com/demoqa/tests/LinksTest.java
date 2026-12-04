
package com.demoqa.tests;

import java.util.ArrayList;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.LinksPages;

public class LinksTest extends BaseTest {

    @Test
    public void verifyHomeLink() {

        driver.get("https://demoqa.com/links");

        LinksPages links = new LinksPages(driver);

        // Click Home link
        links.clickHome();

        // Switch to new tab
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));

        // Verify homepage
        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, "demosite");

        System.out.println("Home link navigation successful!");
    }
}
