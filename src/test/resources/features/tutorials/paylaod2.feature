Feature: Payload update - Reflection Alternative

  Scenario: Reflection alternative test 1
    Given I load payload2 from "payload/customer.json"
    And I print payload2
    When I update payload2 "$customers.test" with:
      | customer[0].id | customer[0].name | customer[0].nip | customer[0].pesel | customer[1].pesel | customer[5].nip |
      | 999            |                  | $nip.@nip       | $pesel.@pesel     | $pesel.@pesel     | abc             |
    And I print payload2

  Scenario: Reflection alternative test 2
    Given I load payload2 from "payload/customer.json"
    And I print payload2
    When I update payload2 "customers.test" with:
      | customer[0].id | customer[0].name | customer[0].nip | customer[0].pesel | customer[1].pesel | customer[5].nip |
      | 999            |                  | $nip.@nip       | $pesel.@pesel     | $pesel.@pesel     | abc             |
    And I print payload2

  Scenario: Reflection alternative test 3
    Given I load payload2 from "payload/customer.json"
    And I print payload2
    When I update payload2 "customers" with:
      | customer[0].id | customer[0].name | customer[0].nip | customer[0].pesel | customer[1].pesel | customer[5].nip |
      | 999            |                  | $nip.@nip       | $pesel.@pesel     | $pesel.@pesel     | abc             |
    And I print payload2