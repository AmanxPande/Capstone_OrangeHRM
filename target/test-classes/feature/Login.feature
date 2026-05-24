@Smoke
@Login

Feature: Login Module

Scenario: Valid Login

When user login with username "Admin" and password "admin123"

Then dashboard page should display

Scenario: Login with invalid username

When user login with username "WrongUser" and password "admin123"

Then invalid credential message should display



Scenario: Login with invalid password

When user login with username "Admin" and password "wrong123"

Then invalid credential message should display


@BlankCredentials
Scenario: Login with blank credentials

When user login with username "" and password ""

Then required message should display



@LoginUI
Scenario: Verify login page UI elements

Then login page elements should display