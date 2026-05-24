package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utilities.DriverFactory;

public class LoginSteps {

	LoginPage login;

	@When("user login with username {string} and password {string}")
	public void loginData(String username, String password) throws Exception {

		login = new LoginPage(DriverFactory.getDriver());

		login.login(username, password);

	}

	@Then("dashboard page should display")
	public void verifyDashboard() throws Exception {

		Assert.assertTrue(

				login.verifyDashboard()

		);

	}

	@Then("invalid credential message should display")
	public void verifyInvalid() throws Exception {

		Assert.assertEquals(

				login.verifyInvalidMessage(),

				"Invalid credentials"

		);

	}

	@When("user clicks login button")
	public void clickLoginButton() throws Exception {

		login = new LoginPage(DriverFactory.getDriver());

		login.clickLogin();

	}

	@Then("required message should display")
	public void verifyRequiredMgs() throws Exception {

		Assert.assertTrue(

				login.verifyRequiredMessage()

		);

	}

	@Then("login page elements should display")
	public void verifyLoginUI() throws Exception {

		login = new LoginPage(DriverFactory.getDriver());

		Assert.assertTrue(

				login.verifyLoginUI()

		);

	}

}