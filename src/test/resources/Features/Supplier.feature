@SupplierFeature
Feature: Supplier Test Functionality
Verify inventory creation after successful login

Scenario: Create a new supplier
    When user clicks on main menu
    And user navigates to supplier 
    And user clicks on New Supplier button
    And user fills supplier details
    And user clicks on Save button
    Then user verifies Supplier is created successfully 
 