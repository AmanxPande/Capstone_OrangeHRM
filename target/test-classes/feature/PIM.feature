@Smoke
@PIM

Feature: PIM Module


Background:

When user login with username "Admin" and password "admin123"



@AddEmployee
Scenario: Add a new employee

When User opens PIM module

And User adds new employee

Then Employee should be created successfully


@SearchEmployee
Scenario: Search employee by ID

When User opens PIM module

And User searches employee ID "2525"

Then Employee should be displayed


@EditEmployee
Scenario: Edit employee details

When User opens PIM module

And User searches employee ID "2525"

Then Employee should be displayed

When User edits employee

Then Employee should be edited



@DeleteEmployee
Scenario: Delete employee record

When User opens PIM module

And User searches employee ID "2525"

Then Employee should be displayed

When User deletes employee

Then Employee should be deleted



