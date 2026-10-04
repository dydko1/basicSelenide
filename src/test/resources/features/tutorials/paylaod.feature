Feature: Payload - workshop tutorial

  Scenario: Update payload test1
    Given I load payload from "payload/customer.json"
    And I print payload
    When I update "$customers" with:
      | customer[0].id | customer[0].name | customer[0].nip |
      | 999            |                  | $nip.@nip       |
    And I print payload

  Scenario: Update payload test2
    Given I load payload from "payload/customer.json"
    And I print payload
    When I update "customers.test" with:
      | customer[0].id | customer[0].name | customer[0].nip | customer[0].pesel | customer[1].pesel | customer[5].nip | customer[4].nip |
      | 999            |                  | $nip.@nip       | $pesel.@pesel     | $pesel.@pesel     | abc             | blabla          |
    And I print payload

  Scenario: Update payload test3
    Given I load payload from "payload/customer.json"
    And I print payload
    When I update "customers.t" with:
      | customer[0].id | customer[0].name | customer[0].nip | customer[0].pesel | customer[1].pesel | customer[5].nip | customer[4].nip |
      | 999            |                  | $nip.@nip       | $pesel.@pesel     | $pesel.@pesel     | abc             | blabla          |
    And I print payload

