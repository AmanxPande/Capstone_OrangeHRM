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



@AddEditDelete
Scenario: Add Edit Delete user

When user clicks admin tab

And user clicks add button

And user enters user details

And user edits user

And user deletes user

Then user should be deleted