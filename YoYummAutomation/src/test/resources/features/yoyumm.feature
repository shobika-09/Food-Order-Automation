Feature: YoYumm food order flow

  Scenario: Login and add burger to cart
    Given user opens YoYumm website
    When user logs in with valid credentials
    And user searches burger from home page
    And user selects Burger King restaurant
    And user adds Double Cheeseburger to cart
    Then burger should be added to cart

