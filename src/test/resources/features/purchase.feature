Feature: Product Purchase
  As a customer
  I want to be able to add products to the cart and purchase them
  So that I can complete an order successfully

  @purchaseFlowSuccess
  Scenario Outline: Complete purchase flow
    Given the customer is on the home page
    When the customer adds first product "<firstProduct>" to the cart
    And returns to the home page
    And adds second product "<secondProduct>" to the cart
    And navigates to the cart
    And places the order using data from "<jsonFile>"
    Then the purchase success alert should display the correct details from "<jsonFile>"

    Examples:
      | firstProduct      | secondProduct    | jsonFile           |
      | Samsung galaxy s6 | Nokia lumia 1520 | checkout_data.json |

