
package com.demoqa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.WebTablesPages;

public class WebTablesTest extends BaseTest {

    @Test
    public void verifyWebTables() {

        driver.get("https://demoqa.com/webtables");

        WebTablesPages table = new WebTablesPages(driver);

        // Add employee
        table.addEmployee();

        System.out.println("Employee added successfully!");

        // Verify employee
        Assert.assertTrue(table.verifyEmployee(),
                "Employee was not added!");

        System.out.println("Employee details verified successfully!");
    }
}
