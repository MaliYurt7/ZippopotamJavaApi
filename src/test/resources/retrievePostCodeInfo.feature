@smoke

Feature: Zippopotam.us API - Retrieve Postal Code Information

#  The API base structure is:
#  - Postal Code Lookup: api.zippopotam.us/{country}/{postal-code}
#  - City to Zip Lookup: api.zippopotam.us/{country}/{state}/{city}
#
#  Example:
#  - Postal Code: api.zippopotam.us/us/90210
#  - City to Zip: api.zippopotam.us/us/ma/belmont



  @smoke_1
  Scenario: Successful lookup with a valid US postal code
    And Given base URL with GET method with path params country "US" and postal code "90210"
    Then response status is 200
    And JSON contains "country" "United States"
    And "places" array has at least 1 element

  @smoke_1
  Scenario: Successful lookup with a valid GB postal code
    And Given base URL with GET method with path params country "GB" and postal code "G31"
    Then response status is 200
    And JSON contains "country" "Great Britain"

  @smoke_1
  Scenario: Error with unsupported country (e.g., TR)
    And Given base URL with GET method with path params country "TR" and postal code "12345"
    Then response status is 404

  @smoke_1
  Scenario: Error with invalid postal code format such as letters in US code
    And Given base URL with GET method with path params country "US" and postal code "abc123"
    Then response status is 404

  @smoke_1
  Scenario Outline: Error responses with different invalid data types
    And Given base URL with GET method with path params country "<country>" and postal code "<zipcode>"
    Then response status is <status>
    Examples:
      | country | zipcode | status |
      | us      | 99999   | 404    |
      | gb      | abc     | 404    |


  @smoke_2
  Scenario: Validate City-to-Zip response schema (US - Belmont)
    And GET method with path params country "US", state "MA" and city "Belmont"
    Then response status is 200
    And response matches CountryPostalCode schema
