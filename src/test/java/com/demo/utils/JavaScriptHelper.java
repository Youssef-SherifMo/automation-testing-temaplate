package com.demo.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class JavaScriptHelper {
    JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();

    public void scrollToElement(WebElement element){
        js.executeScript("arguments[0].scrollIntoView({ behavior: 'smooth', block: 'center' });", element);
    }
}
