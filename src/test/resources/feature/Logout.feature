@Smoke
@Logout

Feature: Logout Module


Background:

When user login with username "Admin" and password "admin123"



@VerifyLogout
Scenario: Verify logout functionality

When User logs out

Then Login page should be displayed