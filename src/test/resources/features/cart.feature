Feature: cart in Swag Labs

    Scenario: Add and remove products from cart
    Given John opens the web app
    When he logs in with username "standard_user" and password "secret_sauce"
        And he adds the product "Sauce Labs Backpack" to the cart
        And he adds the product "Sauce Labs Bike Light" to the cart
    Then the cart should show 2 items

    When he removes the product "Sauce Labs Backpack" from the cart
    Then the cart should show 1 items
