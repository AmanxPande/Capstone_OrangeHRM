package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BaseClass;

public class MyInfoPage extends BaseClass {

	public MyInfoPage(WebDriver driver) {
		super(driver);
	}

	// ================= Navigation =================

	@FindBy(xpath = "//span[text()='PIM']")
	WebElement pimTab;

	@FindBy(xpath = "//label[text()='Employee Id']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	WebElement employeeIDField;

	@FindBy(xpath = "//button[normalize-space()='Search']")
	WebElement searchBtn;

	@FindBy(xpath = "//i[contains(@class,'bi-pencil-fill')]")
	WebElement editBtn;

	@FindBy(xpath = "//span[text()='No Records Found']")
	WebElement noRecordFound;

	// ================= Contact Details =================

	@FindBy(xpath = "//a[text()='Contact Details']")
	WebElement contactDetailsTab;

	// Street 1

	@FindBy(xpath = "(//input[contains(@class,'oxd-input')])[2]")
	WebElement street1Field;

	// City

	@FindBy(xpath = "(//input[contains(@class,'oxd-input')])[4]")
	WebElement cityField;

	// State

	@FindBy(xpath = "(//input[contains(@class,'oxd-input')])[5]")
	WebElement stateField;

	// Zip

	@FindBy(xpath = "(//input[contains(@class,'oxd-input')])[6]")
	WebElement zipField;

	// Mobile

	@FindBy(xpath = "(//input[contains(@class,'oxd-input')])[8]")
	WebElement mobileField;

	// Work Email

	@FindBy(xpath = "(//input[contains(@class,'oxd-input')])[10]")
	WebElement workEmailField;

	// Save button

	@FindBy(xpath = "(//button[@type='submit'])[1]")
	WebElement saveBtn;

	// ================= Methods =================

	public void updateContactDetails() throws InterruptedException {

		Thread.sleep(2000);

		pimTab.click();

		Thread.sleep(3000);

		// Search employee

		employeeIDField.sendKeys("2525");

		searchBtn.click();

		Thread.sleep(2000);

		// Handle employee not found

		try {

			if (noRecordFound.isDisplayed()) {
				System.out.println("Employee not found");
				return;

			}

		}

		catch (Exception e) {

			System.out.println("Employee found");

		}

		// Open employee details

		try {
			editBtn.click();

		}

		catch (Exception e) {
			System.out.println("Edit button not found");

			return;

		}

		Thread.sleep(2000);

		// Contact Details

		contactDetailsTab.click();

		Thread.sleep(2000);

		// Street

		street1Field.sendKeys(Keys.CONTROL + "a");

		street1Field.sendKeys(Keys.BACK_SPACE);

		street1Field.sendKeys("Pune");
		Thread.sleep(2000);
		// City

		cityField.sendKeys(Keys.CONTROL + "a");

		cityField.sendKeys(Keys.BACK_SPACE);

		cityField.sendKeys("Pune");
		Thread.sleep(2000);
		// State

		stateField.sendKeys(Keys.CONTROL + "a");

		stateField.sendKeys(Keys.BACK_SPACE);

		stateField.sendKeys("Maharashtra");
		Thread.sleep(2000);
		// Zip

		zipField.sendKeys(Keys.CONTROL + "a");

		zipField.sendKeys(Keys.BACK_SPACE);

		zipField.sendKeys("411028");
		Thread.sleep(2000);
		// Mobile

		mobileField.sendKeys(Keys.CONTROL + "a");

		mobileField.sendKeys(Keys.BACK_SPACE);

		mobileField.sendKeys("9876543210");
		Thread.sleep(2000);
		// Work Email

		workEmailField.sendKeys(Keys.CONTROL + "a");

		workEmailField.sendKeys(Keys.BACK_SPACE);

		workEmailField.sendKeys("test122@orangehrm.com");

		Thread.sleep(2000);

		saveBtn.click();

	}

	// Verify update

	public boolean verifyContactUpdated() throws InterruptedException {
		Thread.sleep(2000);
		try {

			String mobile = mobileField.getAttribute("value");

			String email = workEmailField.getAttribute("value");

			return mobile.equals("9876543210")

					&&

					email.equals("test122@orangehrm.com");

		}

		catch (Exception e) {

			return false;

		}

	}

}