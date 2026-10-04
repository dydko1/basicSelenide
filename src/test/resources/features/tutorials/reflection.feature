Feature: Reflection - workshop tutorial

  Scenario: Create customer request dynamically
    Given I use request model "CustomerRequest"
    And I set request field "firstName" to "Mirek"
    And I set request field "lastName" to "Dyduch"
    When I send request

  Scenario: Create user request dynamically
    Given I use request model "UserRequest"
    And I set request field "name" to "Mirosław"
    And I set request field "email" to "miro@wp.pl"
    When I send request