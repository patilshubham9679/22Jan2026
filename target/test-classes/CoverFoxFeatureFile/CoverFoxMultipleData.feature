Feature: Multiple Data test for CoverFox HelthInsurance
Scenario Outline: TC01:Validate CoverFox Health Insurance plan for single person with multiple test Data
Given I am on Home Page
When I click On Get Started button
And I click on Next button
And I provide age as "<age>" and click on next button
And I provie pincode as "<pincode>" ,MobNumber as "<mobNum>" and click on continue buttons
Then matching Helth Insurance Plan should be displayed as "<results>"
Examples:
|age|pincode|mobNum|results|
|20|411044|8080801214|44|
|23|411045|9090121214|96|
|35|416504|9414237412|49|








#Scenario: Validate CoverFox Helth Insurance Plan for single person
#Given I am on Home Page
#When I click On Get Started button
#And I click on Next button
#And I provide age as "34" and click on next button
#And I provie pincode as "411046" ,MobNumber as "9090901212" and click on continue buttons
#Then matching Helth Insurance Plan should be displayed as "48"

