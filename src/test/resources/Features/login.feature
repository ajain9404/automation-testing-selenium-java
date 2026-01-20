@LoginTest

Feature: Verify user login functionality 
Scenario: Login to the purna page 
Given user is on the login page
When user enters valid username and password 
When user clicks on login button
Then user will be redirected to dashboard page