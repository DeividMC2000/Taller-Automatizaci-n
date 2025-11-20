Feature: Authentication in Swag Labs

  Scenario: Standard user logs in successfully
    Given John opens the web app
    When he logs in with username "standard_user" and password "secret_sauce"
    Then he should see the products inventory

  Scenario: Locked-out user sees an error message
    Given John opens the web app
    When he logs in with username "locked_out_user" and password "secret_sauce"
    Then the error message "Epic sadface: Sorry, this user has been locked out." should be displayed

  Scenario: Invalid credentials
    Given John opens the web app
    When he logs in with username "standard_user" and password "bad_pass"
    Then the error message "Epic sadface: Username and password do not match" should be displayed

  Scenario: Empty credentials
    Given John opens the web app
    When he logs in with username "" and password ""
    Then the error message "Epic sadface: Username is required" should be displayed