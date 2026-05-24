package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BaseClass;

public class LoginPage extends BaseClass {

	public LoginPage(WebDriver driver) {

		super(driver);

	}

	// ================= Locators =================

	@FindBy(name = "username")
	WebElement txtUsername;

	@FindBy(name = "password")
	WebElement txtPassword;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement btnLogin;

	@FindBy(xpath = "//h6")
	WebElement dashboard;

	@FindBy(xpath = "//p[contains(@class,'oxd-alert-content-text')]")
	WebElement invalidMsg;

	@FindBy(xpath = "//span[text()='Required']")
	List<WebElement> requiredMsg;

	@FindBy(xpath = "//img[@alt='company-branding']")
	WebElement logo;

	// ================= Methods =================

	public void login(String username, String password) throws Exception {

		Thread.sleep(2000);

		txtUsername.sendKeys(username);

		Thread.sleep(1000);

		txtPassword.sendKeys(password);

		Thread.sleep(1000);

		btnLogin.click();

		Thread.sleep(3000);

	}

	public void clickLogin() throws Exception {

		Thread.sleep(3000);

		btnLogin.click();

	}

	public boolean verifyDashboard() throws Exception {

		Thread.sleep(4000);

		return dashboard.isDisplayed();

	}

	public String verifyInvalidMessage() throws Exception {

		Thread.sleep(3000);

		return invalidMsg.getText();

	}

	public boolean verifyRequiredMessage() throws Exception {

		Thread.sleep(2000);

		return requiredMsg.size() == 2;

	}

	public boolean verifyLoginUI() throws Exception {

		Thread.sleep(2000);

		return txtUsername.isDisplayed()

				&&

				txtPassword.isDisplayed()

				&&

				btnLogin.isDisplayed()

				&&

				logo.isDisplayed();

	}

}