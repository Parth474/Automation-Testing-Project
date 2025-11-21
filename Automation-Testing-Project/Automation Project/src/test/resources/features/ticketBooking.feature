Feature: Ticket Booking Validation

	Scenario: TB-01-TC01 Validate Name Field is Mandatory
	  Given I open ticket booking page
	  When I leave name blank and fill other fields
	  And I submit the ticket booking form
	  Then I should see name field error
	
	Scenario: TB-01-TC03 Validate Phone Number
	  Given I open ticket booking page
	  When I leave phone field blank
	  And I submit the ticket booking form
	  Then I should see phone number error
	
	Scenario: TB-02-TC06 Date Field Rejects Invalid Format
	  Given I open ticket booking page
	  When I enter invalid date format
	  And I submit the ticket booking form
	  Then I should see date field error
	
	Scenario: TB-06-TC13 Fill all mandatory and optional fields with valid data
	  Given I open ticket booking page
	  When I fill all mandatory and optional fields with valid data
	  And I submit the ticket booking form
	  Then I should see booking confirmation
