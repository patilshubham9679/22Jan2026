Feature: CoverFox Helth Insunace Test
Background:
Given I am on Home Page

 @login
Scenario: TC01:Validate CoverFox Helth Insurance Plan for single person

When I click On Get Started button
And I click on Next button
And I provide age as "34" and click on next button
And I provie pincode as "411046" ,MobNumber as "9090901212" and click on continue buttons
Then matching Helth Insurance Plan should be displayed as "48"

@createAccount
Scenario: TC02:Validate CoverFox car Insurance

When I click on carInsurance button
And I provide valid RTO number and click on view quotes button
And I provide valid details and on Click view quotes button
Then I should get plan details

Scenario: TC03:Validate CoverFox Bike Insurance

When I click on bikeInsurance button
And I provide valid RTO number and click on view quotes button
And I provide valid details and on Click view quotes button
Then I should get plan details