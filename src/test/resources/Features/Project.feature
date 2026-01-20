@ProjectTest
Feature: Verify Project Functionality
Scenario: Project details are added successfully
   When user clicks on main menu
  When user navigates to project link
  When user clicks on add new project
  When user fills the project details
  And user clicks on save button
  Then project details are added successfully
