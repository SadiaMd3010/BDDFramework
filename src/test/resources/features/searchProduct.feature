@Product
Feature: Search and Place order of Products


  Scenario Outline: Search Experience for product search in home and offers page
    Given user is on GreenCart Landing page
    When user searches with short name "<Name>" and extracts the actual name of the product
    Then user searches for the same short name in offers page to check if product exists
    And validate product name in offers page matches with landing page

    Examples:
    | Name |
    |  Tom |
    | Beet |

    @cart
    Scenario: Add Product to Cart
      Given user is on GreenCart Landing page
      When user searches with short name "Tom" and adds to cart
      Then user checks same product is  added to cart
      And verify apply and place order buttons are displayed



