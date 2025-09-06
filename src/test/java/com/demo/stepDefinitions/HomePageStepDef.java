package com.demo.stepDefinitions;

import com.demo.pages.CheckoutPageLocators;
import com.demo.pages.HomePageLocators;
import com.demo.pages.ShoppingCartPageLocators;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HomePageStepDef {
    Scenario scenario;
    HomePageLocators homePage;
    ShoppingCartPageLocators shoppingCartPage;
    CheckoutPageLocators checkoutPage;

    @Before
    public void setUp(Scenario scenario){
        System.out.println(">>> Scenario is starting <<<");
        this.scenario = scenario;
        shoppingCartPage = new ShoppingCartPageLocators();
        homePage = new HomePageLocators();
        checkoutPage = new CheckoutPageLocators();
    }

    @Given("user on the automation practice homepage")
    public void user_on_the_automation_practice_homepage() {
        homePage.navigateToHomePage();
    }

    @Then("user should see the {string} book along with its price {string}")
    public void user_should_see_the_book_along_with_its_price(String expectedBookTitle, String expectedBookPrice) {
        String actualBookTitle = homePage.getBookTitle();
        String actualBookPrice = homePage.getBookPrice();

        assertEquals(expectedBookTitle,actualBookTitle);
        assertEquals(expectedBookPrice,actualBookPrice);
    }

    @When("user click on add to basket button")
    public void user_click_on_add_to_basket_button() {
        homePage.clickOnAddToBasketButton();
    }


    @Then("user should see the {string} book with its details in the cart")
    public void user_should_see_the_book_with_its_details_in_the_cart(String productTitle) {
        String actualProductTitle = shoppingCartPage.getProductName();
        assertEquals(productTitle, actualProductTitle,"Book title does not match" );

        String actualProductPrice = shoppingCartPage.getProductPrice();
        assertEquals("₹400.00", actualProductPrice, "Product price does not match");

        String actualProductQuantity = shoppingCartPage.getProductQuantity();
        assertEquals( "1" , actualProductQuantity, "Product quatity does not match");

        String actualProductTotal = shoppingCartPage.getProductTotal();
        assertEquals("₹408.00" , actualProductTotal, "Product total prize does not match");
    }

    @Then("user should see the Billing Details form displayed")
    public void user_should_see_the_billing_details_form_displayed() {
        assertTrue(checkoutPage.isBillingDetailsDisplayed());
    }

    @When("user click on shopping cart icon")
    public void user_click_on_shopping_cart_icon() {
        homePage.clickOnShoppingCartIcon();
    }

    @When("user click on proceed to checkout button")
    public void user_click_on_proceed_to_checkout_button() {
        shoppingCartPage.clickOnProceedToCheckoutButton();
    }
}