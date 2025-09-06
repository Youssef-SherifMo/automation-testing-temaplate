package com.demo.pages;

import com.demo.utils.DriverManager;
import com.demo.utils.JavaScriptHelper;
import com.demo.utils.WaitUtility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageLocators {
    @FindBy(xpath = "//h3[normalize-space()='Thinking in HTML']")
    WebElement bookTitle;

    @FindBy(xpath = "//ins//span[contains(@class,'woocommerce-Price-amount amount')]")
    WebElement bookPrice;

    @FindBy(css = ".button.product_type_simple.add_to_cart_button.ajax_add_to_cart[rel='nofollow'][href='/?add-to-cart=163']")
    WebElement addToBasketButton;

    @FindBy(xpath = "/html/body/div[1]/div[1]/header/div[2]/nav/ul/li[6]")
    WebElement shoppingCartIcon;

    JavaScriptHelper js;
    WaitUtility wait;


    public HomePageLocators() {
        PageFactory.initElements(DriverManager.getDriver(), this);
        js = new JavaScriptHelper();
        wait = new WaitUtility();
    }

    public void navigateToHomePage() {
        DriverManager.getDriver().navigate().to("https://practice.automationtesting.in");

    }

    public String getBookTitle() {
        js.scrollToElement(bookTitle);
        wait.implicitWait(20);
        return bookTitle.getText();
    }

    public String getBookPrice() {
        return bookPrice.getText();
    }

    public void clickOnAddToBasketButton() {
        try {
            wait.implicitWait(10);
            addToBasketButton.click();
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public void clickOnShoppingCartIcon() {
        shoppingCartIcon.click();
    }
}
