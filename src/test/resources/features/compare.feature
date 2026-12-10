@compare
Feature: Comparing phones, currency and reviews on a phone
  As a shopper on a phone
  I want to compare phones, see prices in my currency and read honest reviews
  So that I choose the right one

  Background:
    Given I open the store on a phone

  Scenario: Adding a phone to the comparison shows a success message
    Given I open the "HTC Touch HD" product page
    When I add the product to the comparison
    Then I see the success message "Success: You have added HTC Touch HD to your product comparison!"

  Scenario: Two phones are compared side by side with their prices
    Given I open the "HTC Touch HD" product page
    And I add the product to the comparison
    And I open the "iPhone" product page
    And I add the product to the comparison
    When I open the comparison page
    Then the comparison lists:
      | HTC Touch HD | $122.00 |
      | iPhone       | $123.20 |

  Scenario: Switching the currency to Euro converts the price and the cart total
    Given I open the "HTC Touch HD" product page
    When I switch the currency to "EUR"
    Then the product price is "95.72€"
    And the header cart total is "0 item(s) - 0.00€"

  Scenario: A review needs a rating
    Given I open the "HTC Touch HD" product page
    When I write a review as "Ajit" rated 0 saying "A solid phone with a bright screen and good battery life"
    Then the review warning is "Warning: Please select a review rating!"

  Scenario: A review needs at least 25 characters
    Given I open the "HTC Touch HD" product page
    When I write a review as "Ajit" rated 4 saying "Too short"
    Then the review warning is "Warning: Review Text must be between 25 and 1000 characters!"
