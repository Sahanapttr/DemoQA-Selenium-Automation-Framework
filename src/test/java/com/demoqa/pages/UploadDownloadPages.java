
package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UploadDownloadPages {

    WebDriver driver;

    By uploadFile = By.id("uploadFile");
    By uploadedFilePath = By.id("uploadedFilePath");
    By downloadButton = By.id("downloadButton");

    public UploadDownloadPages(WebDriver driver) {
        this.driver = driver;
    }

    public void uploadFile(String filePath) {
        driver.findElement(uploadFile).sendKeys(filePath);
    }

    public String getUploadedFileName() {
        return driver.findElement(uploadedFilePath).getText();
    }

    public void clickDownload() {
        driver.findElement(downloadButton).click();
    }
}
