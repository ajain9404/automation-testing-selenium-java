@InventoryTest1
Feature: Inventory Functionality
  Verify inventory creation after successful login

  Scenario: Create a new inventory item
    When user clicks on main menu
    And user navigates to supplier inventory
    And user clicks on Add New Item button
    And user fills all item details
    And user clicks on Add Item button
   Then user verifies inventory is created successfully
