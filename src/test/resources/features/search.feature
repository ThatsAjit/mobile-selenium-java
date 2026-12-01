@search
Feature: Mobile search
  As a shopper on a phone
  I want to search the store
  So that I can find a phone quickly

  Scenario: Searching finds matching products
    Given I open the store on a phone
    When I search for "iPhone"
    Then the search heading is "Search - iPhone"
    And the products listed are:
      | iPhone |

  Scenario: Searching for an unknown term finds nothing
    Given I open the store on a phone
    When I search for "zzzz-no-such-product"
    Then I see the message "There is no product that matches the search criteria."
