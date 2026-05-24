package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BaseClass;

public class LogoutPage extends BaseClass {

	public LogoutPage(WebDriver driver) {
		super(driver);
	}

	// Profile dropdown

	@FindBy(xpath = "//span[contains(@class,'oxd-userdropdown-tab')]")
	WebElement profileDropdown;

	// Logout option

	@FindBy(xpath = "//a[text()='Logout']")
	WebElement logoutBtn;

	// Username field on login page

	@FindBy(xpath = "//input[@name='username']")
	WebElement usernameField;

	// Logout

	public void logout() throws InterruptedException {

		Thread.sleep(1000);

		profileDropdown.click();

		Thread.sleep(2000);

		logoutBtn.click();

		Thread.sleep(1000);

	}

	// Verify login page opened

	public boolean verifyLogout() {

		try {
			return usernameField.isDisplayed();
		}
		catch (Exception e) {
			return false;

		}

	}

}