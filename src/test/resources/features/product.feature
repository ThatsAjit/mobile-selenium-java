@product
Feature: Product and cart on a phone
  As a shopper on a phone
  I want to view a phone and manage my cart
  So that I can buy it

  Background:
    Given I open the store on a phone
    And I open the "HTC Touch HD" product page

  Scenario: Product page shows the name and price
    Then the product name is "HTC Touch HD"
    And the product price is "$122.00"

  Scenario: Adding the product shows a success message and updates the cart total
    When I add the product to the cart
    Then I see the success message "Success: You have added HTC Touch HD to your shopping cart!"
    And the header cart total is "1 item(s) - $122.00"

  Scenario: Cart page shows the item and updates the total when the quantity changes
    Given I add the product to the cart
    When I open the cart page
    Then the cart lists "HTC Touch HD" with quantity 1 and total "$122.00"
    When I change the quantity of "HTC Touch HD" to 2
    Then the cart lists "HTC Touch HD" with quantity 2 and total "$244.00"

  Scenario: Removing the item empties the cart
    Given I add the product to the cart
    And I open the cart page
    When I remove "HTC Touch HD" from the cart
    Then I see the message "Your shopping cart is empty!"
