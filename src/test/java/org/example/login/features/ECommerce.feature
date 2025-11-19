Feature: E-Commerce Website Automation
  As a customer
  I want to login, add products to the cart, sort items, checkout, and logout
  So that I can verify the entire purchase flow works correctly

  @Login
  Scenario Outline: Verify login functionality with valid and invalid credentials
    Given User is on the login page
    When User enters username "<username>" and password "<password>"
    And clicks on the login button
    Then Login should be "<status>"

    Examples:
      | username        | password     | status     |
      | standard_user   | secret_sauce | successful |
      | locked_out_user | secret_sauce | failed     |
      | wrong_user      | wrong_pass   | failed     |

  @AddToCart
  Scenario: Verify “Add to Cart” button adds the correct product
    Given User is logged in with valid credentials
    When User adds "Sauce Labs Backpack" to the cart
    Then The cart should display 1 item
    And The cart should contain "Sauce Labs Backpack"
#
  @Sort
  Scenario: Verify sorting products by price (Low to High)
    Given User is on the products page
    When User selects sort option "Price (low to high)"
    Then Products should be sorted in ascending order by price

  @Checkout
  Scenario Outline: Verify checkout flow and order confirmation
    Given User has items in the cart
    When User proceeds to checkout
    And enters first name "<firstname>", last name "<lastname>", and postal code "<zipcode>"
#   And confirms the order
#   Then Order should be placed successfully
#    And User should see a confirmation message "Thank you for your order!"

    Examples:
      | firstname | lastname | zipcode |
      | John      | Doe      | 560001  |
#      | Gouthami  | S        | 600100  |

  @Logout
  Scenario: Verify logout redirects to login page
    Given User is logged in
    When User clicks on "logout" button
    Then User should be redirected to login page
