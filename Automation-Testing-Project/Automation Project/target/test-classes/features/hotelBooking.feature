Feature: Hotel Booking Form Validation

  Scenario: Validate Full Name is Mandatory
    Given I open hotel booking page
    When I leave first and last name blank and fill other fields
    And I submit the hotel booking form
    Then I should see error message displayed

  Scenario: Validate Email Format
    Given I open hotel booking page
    When I enter left blank email format
    And I submit the hotel booking form
    Then I should see error message displayed

  Scenario: Validate Guests Count must be at least 1
    Given I open hotel booking page
    When I enter guests count as zero
    And I submit the hotel booking form
    Then I should see error message displayed

  Scenario: Validate Successful Hotel Booking
    Given I open hotel booking page
    When I enter valid booking details
    And I submit the hotel booking form
    Then I should see the booking confirmation
