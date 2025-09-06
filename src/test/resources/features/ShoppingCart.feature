Feature: Book purchase flow

  Scenario: To verify adding Thinking in HTML book to the basket and proceeding to checkout
    Given user on the automation practice homepage
    Then user should see the "Thinking in HTML" book along with its price "₹400.00"
    When user click on add to basket button
    And user click on shopping cart icon
    Then user should see the "Thinking in HTML" book with its details in the cart
    When user click on proceed to checkout button
    Then user should see the Billing Details form displayed

