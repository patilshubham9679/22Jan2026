Feature: CoverFox Helth Insunace Test
@1stSceanrio
Scenario: TC01 :Validate CoverFox Helth Insurance Plan for single person
Given I am on Home Page
When I click On Get Started button
And I click on Next button
And I provide age as "34" and click on next button
And I provie pincode as "411046" ,MobNumber as "9090901212" and click on continue buttons
Then matching Helth Insurance Plan should be displayed as "48"

@2ndSceanrio
Scenario: TC02: Validate Error Msg Adress Details Page
Given I am on Home Page
When I click On Get Started button
And I click on Next button
And I provide age as "34" and click on next button
And I click on continue buttons
Then Validate Error Message

