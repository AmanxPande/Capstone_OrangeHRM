package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LogoutPage;
import utilities.DriverFactory;

public class LogoutSteps {

	LogoutPage logout =
	new LogoutPage(
			DriverFactory.getDriver()
	);


	@When("User logs out")
	public void user_logs_out()
			throws InterruptedException
	{

		logout.logout();

	}


	@Then("Login page should be displayed")
	public void login_page_should_be_displayed()
	{

		Assert.assertTrue(	logout.verifyLogout());

	}

}