
package com.demoqa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.UploadDownloadPages;

public class UploadDownloadTest extends BaseTest {

    @Test
    public void verifyUploadDownload() {

        driver.get("https://demoqa.com/upload-download");

        UploadDownloadPages page = new UploadDownloadPages(driver);

        // Upload file
        page.uploadFile("C:\\Users\\sahan\\OneDrive\\Desktop\\sample.txt");

        // Verify uploaded file
        String uploadedFile = page.getUploadedFileName();

        Assert.assertTrue(uploadedFile.contains("sample.txt"));

        System.out.println("File uploaded successfully!");

        // Click download
        page.clickDownload();

        System.out.println("Download button clicked successfully!");
    }
}
