package com.demo.pages;

import com.demo.utils.DriverManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPageLocators {
    @FindBy(xpath = "/html/body/div[1]/div[2]/div/div/div/div/div[1]/form[3]/div[1]/div[1]/div")
    WebElement billingDetails;


    public CheckoutPageLocators(){
        PageFactory.initElements(DriverManager.getDriver(), this);
    }

    public boolean isBillingDetailsDisplayed(){
        return billingDetails.isDisplayed();
    }
}
