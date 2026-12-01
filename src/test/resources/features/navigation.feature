@navigation
Feature: Mobile navigation
  As a shopper on a phone
  I want the store to adapt to my small screen
  So that I can browse categories through the mobile menu

  Scenario: The store opens in a phone viewport with a collapsed menu
    Given I open the store on a phone
    Then the viewport is narrower than 500 pixels
    And the menu button is visible
    And the category menu is collapsed

  Scenario: Opening the menu shows the categories
    Given I open the store on a phone
    When I open the menu
    Then the category menu lists:
      | Desktops           |
      | Laptops & Notebooks |
      | Phones & PDAs      |
      | Cameras            |

  Scenario: Navigating to Phones & PDAs lists the phones
    Given I open the store on a phone
    When I open the menu
    And I choose the "Phones & PDAs" category
    Then the category page heading is "Phones & PDAs"
    And the products listed are:
      | HTC Touch HD  |
      | iPhone        |
      | Palm Treo Pro |
