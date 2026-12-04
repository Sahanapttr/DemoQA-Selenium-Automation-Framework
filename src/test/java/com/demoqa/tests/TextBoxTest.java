
package com.demoqa.tests;

//import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.TextBoxPages;

public class TextBoxTest extends BaseTest {

    @Test
    public void verifyTextBoxForm() {

        // Navigate to Text Box
        driver.get("https://demoqa.com/text-box");

        // Create page class object
        TextBoxPages textBox = new TextBoxPages(driver);

        // Enter form details
        textBox.enterFullName("Sahana");
        textBox.enterEmail("sahana@gmail.com");
        textBox.enterCurrentAddress("Bengaluru, Karnataka");
        textBox.enterPermanentAddress("Gokak, Karnataka");

        // Submit form
        textBox.clickSubmit();

        // Verify all four output values
        Assert.assertEquals(textBox.getOutput("name"), "Name:Sahana");

        Assert.assertEquals(textBox.getOutput("email"), "Email:sahana@gmail.com");

        Assert.assertTrue(textBox.getOutput("currentAddress")
                .contains("Bengaluru, Karnataka"));

        Assert.assertTrue(textBox.getOutput("permanentAddress")
                .contains("Gokak, Karnataka"));
        
    }
}
