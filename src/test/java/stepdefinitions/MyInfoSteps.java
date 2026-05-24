package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.MyInfoPage;
import utilities.DriverFactory;

public class MyInfoSteps {

	MyInfoPage info = new MyInfoPage(DriverFactory.getDriver());

	@When("User updates contact details")
	public void user_updates_contact_details() throws InterruptedException {

		info.updateContactDetails();

	}

	@Then("Contact details should be updated")
	public void contact_details_should_be_updated() throws InterruptedException {

		Assert.assertTrue(info.verifyContactUpdated());

	}

}