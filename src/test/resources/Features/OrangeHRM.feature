@OrangeHRM
Feature: Orange HRM Automation

###################################################
# Background: runs before every scenario
###################################################
Background:
  Given user navigates to LoginPage
  When I enter Username and Password
  Then login should be successful

###################################################
# 1. Open Browser and Launch Application
###################################################
@OpenBrowser
Scenario: Open Browser and Launch Application
  Given I open the browser and launch the application

###################################################
# 2. Login functionality
###################################################
@LoginPass
Scenario Outline: Login functionality
  When I enter "<username>" and "<password>" on the login page
  Then login should be successful

  Examples:
    | username | password |
    | Admin    | admin123 |

###################################################
# 3. Search Functionality
###################################################
@SearchAdmin
Scenario: Navigate to Admin module via sidebar
  When I go to the Admin page from sidebar
  Then I should be redirected to the Admin page

###################################################
# 4. Employee Search in Admin Page
###################################################
@SearchEmployee
Scenario: Search employee in Admin page using Excel data
  Given I am on the Admin page
  When I search employee from excel row 1
  Then Employee search results should be displayed

###################################################
# 5. Add Employee in PIM using Excel data
###################################################
@AddEmployeeExcel
Scenario: Add a new employee in PIM module using Excel data
  Given I am on the Dashboard page
  When I navigate to the PIM module
  And I add a new employee from Excel row 1
  Then the employee record should be created successfully