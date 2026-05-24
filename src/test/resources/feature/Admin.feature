@Smoke
@Admin

Feature: Admin Module

Background:

When user login with username "Admin" and password "admin123"



Scenario: Verify Admin page access after login

When user clicks admin tab

Then admin page should display




Scenario: Search user by username

When user clicks admin tab

And user searches username "Admin"

Then searched user should display



@AddUser
Scenario: Add user

When user clicks admin tab

And user clicks add button

And user enters user details

Then user should be added



@EditUser
Scenario: Edit user

When user clicks admin tab

And user searches username "TestUser12234"

Then searched user should display

And user edits user

Then user should be edited



@DeleteUser
Scenario: Delete user

When user clicks admin tab

And user searches username "AdminA1"

Then searched user should display

And user deletes user

Then user should be deleted
