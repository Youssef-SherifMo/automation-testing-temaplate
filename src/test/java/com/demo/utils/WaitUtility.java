package com.demo.utils;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtility {
    public void implicitWait(int waitTime) {
        DriverManager.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(waitTime));
    }

    public void waitUntilElementIsVisible(WebElement element, int waitTime) {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(waitTime));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
}
