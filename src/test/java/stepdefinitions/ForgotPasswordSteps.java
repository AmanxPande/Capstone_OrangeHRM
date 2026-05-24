package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ForgotPasswordPage;
import utilities.DriverFactory;

public class ForgotPasswordSteps {

	ForgotPasswordPage forgotPassword;

	@When("user clicks forgot password link")
	public void clickForgotPassword() throws InterruptedException {

		forgotPassword = new ForgotPasswordPage(DriverFactory.getDriver());
		forgotPassword.clickForgotPasswordLink();

	}

	@Then("reset password page should display")
	public void displayPasswordPage() throws InterruptedException {
		Assert.assertTrue(forgotPassword.verifyResetPasswordPage());
	}

}
