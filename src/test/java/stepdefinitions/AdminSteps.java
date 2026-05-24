package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.AdminPage;
import utilities.DriverFactory;

public class AdminSteps {

	AdminPage admin;

	@When("user clicks admin tab")
	public void clickAdmin() throws Exception {

		admin = new AdminPage(DriverFactory.getDriver());

		admin.clickAdmin();

	}

	@When("user searches username {string}")
	public void searchUser(String username) throws Exception {

		admin.searchUser(username);

	}

	@Then("admin page should display")
	public void verifyAdmin() throws Exception {

		Assert.assertTrue(admin.verifyAdminPage());

	}

	@Then("searched user should display")
	public void verifySearch() throws Exception {

		Assert.assertTrue(admin.verifyAdminPage());

	}

	@When("user clicks add button")
	public void clickAdd() throws Exception {

		admin.clickAddButton();

	}

	@When("user enters user details")
	public void addUser() throws Exception {

		admin.addUser();

	}

	@Then("user should be added")
	public void verifyAddUser() throws Exception {

		Assert.assertTrue(admin.verifyUserSaved());

	}

	@When("user edits user")
	public void editUser() throws Exception {

		admin.editUser();

	}

	@Then("user should be edited")
	public void verifyEditUser() throws Exception {

		Assert.assertTrue(admin.verifyUserSaved());

	}

	@When("user deletes user")
	public void deleteUser() throws Exception {

		admin.deleteUser();

	}

	@Then("user should be deleted")
	public void verifyDelete() throws Exception {

		Assert.assertTrue(admin.verifyAdminPage());

	}

}
