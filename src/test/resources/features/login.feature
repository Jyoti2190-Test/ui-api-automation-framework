Feature: SauceDemo Login

  @smoke
  Scenario: Successful login to SauceDemo
    Given user is on SauceDemo login page
    When user logs in with valid credentials
    Then user should see products page

  @regression @api
  Scenario: Validate product data between UI and API
    Given user is on SauceDemo login page
    When user logs in with valid credentials
    And user captures first product details from UI
    And user fetches product details from API
    Then UI and API product data should match

  @api @negative
  Scenario: Validate API returns error for invalid product
    When user fetches invalid product details from API
    Then API should return not found error
