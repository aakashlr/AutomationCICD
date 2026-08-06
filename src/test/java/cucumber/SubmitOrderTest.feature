
@tag
Feature: Purchase the order for the Ecommerce website

Background:
Given I landed on Ecommerce Page


@regression
Scenario Outline: Positive test for Submitting the order
	Given Logged in with username <name> and password <password>
	When  I add the product <productName> to the card
	And  Checkout <productName> and selecting the country <countryName> submit order
	Then "THANKYOU FOR THE ORDER." message is displayed on the confirmation page
	
	
	Examples:
	| name 				| password 				| productName| countryName |
	| lraakash@gmail.com | Automationtesting10! | ZARA COAT 3 | india |
	