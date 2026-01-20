@EmployeeTest
Feature: Verify Employee Functionality 
Scenario: Employee details gets added successfully
When user clicks on main menu
When user clicks on employee link
And user clicks on add new employee button
And user fills the employee details
And user clicks on calculate button
Then user verifies employee data is added successfully
