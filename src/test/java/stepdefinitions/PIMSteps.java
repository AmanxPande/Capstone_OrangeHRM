package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.PIMPage;
import utilities.DriverFactory;

public class PIMSteps {

	PIMPage pim = new PIMPage(DriverFactory.getDriver());

	// ================= Add Employee =================

	@When("User opens PIM module")
	public void user_opens_pim_module() {

		pim.openPIM();

	}

	@When("User adds new employee")
	public void user_adds_new_employee() throws InterruptedException {

		pim.addEmployee();

	}

	@Then("Employee should be created successfully")
	public void employee_should_be_created_successfully() throws InterruptedException {

		Assert.assertTrue(pim.verifyEmployeeCreated());

		pim.captureEmployeeID();

	}

	// ================= Search Employee =================

	@When("User searches employee ID {string}")
	public void user_searches_employee_id(String employeeID) throws InterruptedException {

		pim.searchEmployee(employeeID);

	}

	@Then("Employee should be displayed")
	public void employee_should_be_displayed() throws InterruptedException {

		Assert.assertTrue(pim.verifyEmployeeSearch());

	}

	// ================= Edit Employee =================

	@When("User edits employee")
	public void user_edits_employee() throws InterruptedException {

		pim.editEmployee();

	}

	@Then("Employee should be edited")
	public void employee_should_be_edited() throws InterruptedException {

		Assert.assertTrue(pim.verifyEmployeeEdited());

	}

	// ===================Delete Employee ===================

	@When("User deletes employee")
	public void user_deletes_employee() throws InterruptedException {

		pim.deleteEmployee();

	}

	@Then("Employee should be deleted")
	public void employee_should_be_deleted() throws InterruptedException {

		Assert.assertTrue(pim.verifyEmployeeDeleted());

	}



}