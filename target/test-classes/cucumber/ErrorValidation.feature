@tag
Feature: Login Error Validation

  @ErrorValidation
  Scenario Outline: Negative Testcase for Login

    Given I landed on Ecommerce Page
    Given Logged in with username <name> and password <password>
    Then "Incorrect email or password." Error message is displayed on the login page

    Examples:
      | name                | password          |
      | lraakash@gmail.com  | Automationtes10!  |