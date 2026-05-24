package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BaseClass;

public class ForgotPasswordPage extends BaseClass {

	public ForgotPasswordPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//p[text()=\"Forgot your password? \"]")
	WebElement forgotPassword;

	@FindBy(xpath = "//h6[text()='Reset Password']")
	WebElement resetPasswordPage;

	
	public void clickForgotPasswordLink() throws InterruptedException {
		Thread.sleep(1000);
		forgotPassword.click();
	}
	
	public boolean verifyResetPasswordPage() throws InterruptedException {
		Thread.sleep(1000);
		return resetPasswordPage.isDisplayed();
	}
	
	
	
	
	
	
	
	
}
