Feature: Study Data table in BDD
Scenario: Test Gamil login
Given I m on login Page
When I provides datails and click on login button
|username|password|msg|
|test123|1234|Welcome|
|test987|5678|ThankYou|
Then I should naviagte to inbox