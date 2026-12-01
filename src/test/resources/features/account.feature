@account
Feature: Customer account on a phone
  As a shopper on a phone
  I want to register and sign in
  So that my orders are tied to my account

  Scenario: Registering a new account, logging out and logging back in
    Given I open the store on a phone
    When I register a new account with a unique e-mail
    Then I see the page heading "Your Account Has Been Created!"
    When I log out
    Then I see the page heading "Account Logout"
    When I log in with the new account
    Then I see the page heading "My Account"

  Scenario: Registration requires the mandatory fields and the privacy policy
    Given I open the store on a phone
    When I open the registration page
    And I submit the registration form empty
    Then I see the warning "Warning: You must agree to the Privacy Policy!"
    And the registration form shows the errors:
      | First Name must be between 1 and 32 characters! |
      | Last Name must be between 1 and 32 characters!  |
      | E-Mail Address does not appear to be valid!     |
      | Telephone must be between 3 and 32 characters!  |
      | Password must be between 4 and 20 characters!   |
