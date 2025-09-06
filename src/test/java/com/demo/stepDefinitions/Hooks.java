package com.demo.stepDefinitions;

import com.demo.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;


public class Hooks {
    @After
    public void tearDown(Scenario scenario) {
        try {
            byte[] screenshotBytes = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshotBytes, "image/png", "Scenario Screenshot");

        } catch (WebDriverException e) {
            // e.printStackTrace();
        }
            DriverManager.quitDriver();
        }
    }

