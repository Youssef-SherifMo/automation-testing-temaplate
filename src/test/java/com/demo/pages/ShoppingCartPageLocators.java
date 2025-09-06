package com.demo.pages;

import com.demo.utils.DriverManager;
import com.demo.utils.JavaScriptHelper;
import com.demo.utils.WaitUtility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPageLocators {
    @FindBy(xpath = "//td[@class='product-name']")
    WebElement productName;

    @FindBy(xpath = "//td[@class='product-price']//span[@class='woocommerce-Price-amount amount']")
    WebElement productPrice;

    @FindBy(xpath = "//strong//span[@class='woocommerce-Price-amount amount']")
    WebElement productTotal;

    @FindBy(xpath = "/html/body/div[1]/div[2]/div[1]/div/div/div/div[1]/form/table/tbody/tr[1]/td[5]/div/input")
    WebElement quantity;

    @FindBy(xpath = "//a[@class='checkout-button button alt wc-forward']")
    WebElement proceedToCheckoutButton;

    JavaScriptHelper js;
    WaitUtility waitUtility;


    public ShoppingCartPageLocators() {
        PageFactory.initElements(DriverManager.getDriver(), this);
        js = new JavaScriptHelper();
        waitUtility = new WaitUtility();
    }

    public String getProductName() {
        return productName.getText();

    }

    public String getProductPrice() {
        return productPrice.getText();
    }

    public String getProductTotal() {
        return productTotal.getText();
    }

    public String getProductQuantity() {
        return quantity.getAttribute("value");
    }

    public void clickOnProceedToCheckoutButton() {
        waitUtility.implicitWait(5);
        js.scrollToElement(proceedToCheckoutButton);
        proceedToCheckoutButton.click();
    }

}
