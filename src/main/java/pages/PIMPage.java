package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import base.BaseClass;
import utilities.DriverFactory;

public class PIMPage extends BaseClass {

	public PIMPage(WebDriver driver) {
		super(driver);
	}

	

	// ================= Delete Employee =================

	// Delete icon

	@FindBy(xpath = "//i[contains(@class,'bi-trash')]")
	WebElement deleteEmployeeBtn;

	// Confirm delete button

	@FindBy(xpath = "//button[normalize-space()='Yes, Delete']")
	WebElement confirmDeleteBtn;

	// No records text

	@FindBy(xpath = "//span[text()='No Records Found']")
	WebElement noRecordFound;

	// ==========Licence Number===========

	// Driver License Number

	@FindBy(xpath = "//label[contains(text(),'License Number')]/following::input[1]")
	WebElement licenseNumberField;

	// License Expiry Date

	@FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[1]")
	WebElement licenseExpiryField;

	// ============================================
	// Blood Type dropdown

	@FindBy(xpath = "//label[text()='Blood Type']/following::div[contains(@class,'oxd-select-text')][1]")
	WebElement bloodTypeDropdown;

	// Save Custom Fields button

	@FindBy(xpath = "(//button[@type='submit'])[2]")
	WebElement customFieldSaveBtn;

	// Marital Status dropdown

	// Marital Status dropdown

	@FindBy(xpath = "//label[text()='Marital Status']/following::div[contains(@class,'oxd-select-text')][1]")
	WebElement maritalStatusDropdown;

	// ================== Add Employee Locators ==================

	// PIM module navigation

	@FindBy(xpath = "//span[text()='PIM']")
	WebElement pimTab;

	// Add employee button

	@FindBy(xpath = "//button[normalize-space()='Add']")
	WebElement addEmployeeBtn;

	// Employee form fields

	@FindBy(name = "firstName")
	WebElement firstName;

	@FindBy(name = "middleName")
	WebElement middleName;

	@FindBy(name = "lastName")
	WebElement lastName;

	// Login details toggle

	@FindBy(xpath = "//span[contains(@class,'oxd-switch-input')]")
	WebElement loginDetailsToggle;

	// Username field

	@FindBy(xpath = "//label[text()='Username']/following::input[1]")
	WebElement usernameField;

	// Status

	@FindBy(xpath = "//label[text()='Enabled']")
	WebElement enabledStatus;

	// Password fields

	@FindBy(xpath = "(//input[@type='password'])[1]")
	WebElement passwordField;

	@FindBy(xpath = "(//input[@type='password'])[2]")
	WebElement confirmPasswordField;

	// Save button

	@FindBy(xpath = "//button[@type='submit']")
	WebElement saveButton;

	// Personal Details page

	@FindBy(xpath = "//h6[@class='oxd-text oxd-text--h6 orangehrm-main-title']")
	WebElement personalDetailsHeading;

	// ================================================================

	// Store Employee ID globally

	public static String employeeID;

	// Employee ID field

	@FindBy(xpath = "(//label[text()='Employee Id']/following::input[1])[1]")
	WebElement employeeIDField;

	// ================= Search Employee =================

	@FindBy(xpath = "//label[text()='Employee Id']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	WebElement searchEmployeeIDField;

	@FindBy(xpath = "//button[normalize-space()='Search']")
	WebElement searchBtn;

	@FindBy(xpath = "//div[@class='oxd-table-card']")
	WebElement searchedEmployeeRow;

	// ================= Edit Employee =================

	@FindBy(xpath = "//i[contains(@class,'bi-pencil-fill')]")
	WebElement editEmployeeBtn;

	@FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[2]")
	WebElement dateOfBirthField;

	@FindBy(xpath = "//label[text()='Male']")
	WebElement maleGender;

	@FindBy(xpath = "(//button[@type='submit'])[1]")
	WebElement personalDetailsSaveBtn;

	// ================================================================

	// Method : Open PIM module

	public void openPIM() {

		pimTab.click();

	}

	// Method : Add employee

	public void addEmployee() throws InterruptedException {

		Thread.sleep(2000);

		addEmployeeBtn.click();

		Thread.sleep(1000);

		firstName.sendKeys("Test");

		Thread.sleep(1000);

		middleName.sendKeys("Auto");

		Thread.sleep(1000);

		lastName.sendKeys("User");

		Thread.sleep(1000);

		loginDetailsToggle.click();

		Thread.sleep(2000);

		usernameField.sendKeys("TestUser123");

		Thread.sleep(1000);

		enabledStatus.click();

		Thread.sleep(1000);

		passwordField.sendKeys("Admin@123");

		Thread.sleep(1000);

		confirmPasswordField.sendKeys("Admin@123");

		Thread.sleep(1000);

		saveButton.click();

	}

	// Verify employee creation

	public boolean verifyEmployeeCreated() throws InterruptedException {

		Thread.sleep(3000);

		return personalDetailsHeading.isDisplayed();

	}

	// Capture Employee ID

	public void captureEmployeeID() throws InterruptedException {

		Thread.sleep(2000);

		employeeID = employeeIDField.getAttribute("value");

		System.out.println(employeeID);

	}

	// Search employee

	public void searchEmployee(String employeeID) throws InterruptedException {

		Thread.sleep(2000);

		searchEmployeeIDField.click();

		Thread.sleep(1000);

		searchEmployeeIDField.clear();

		Thread.sleep(1000);

		searchEmployeeIDField.sendKeys(employeeID);

		Thread.sleep(1000);

		searchBtn.click();

		Thread.sleep(3000);

	}

	// Verify search

	public boolean verifyEmployeeSearch() throws InterruptedException {

		Thread.sleep(2000);

		return searchedEmployeeRow.isDisplayed();

	}

	// ===================Edit employee ====================

	// Method : Edit employee details

	public void editEmployee() throws InterruptedException {

		Thread.sleep(2000);

		editEmployeeBtn.click();

		Thread.sleep(2000);

		// ---------------- Driver License Number ----------------

		Thread.sleep(1000);

		licenseNumberField.click();

		licenseNumberField.sendKeys(Keys.CONTROL + "a");

		licenseNumberField.sendKeys(Keys.BACK_SPACE);

		Thread.sleep(1000);

		licenseNumberField.sendKeys("MH123456789");

		// ---------------- License Expiry Date ----------------

		Thread.sleep(1000);

		licenseExpiryField.click();

		licenseExpiryField.sendKeys(Keys.CONTROL + "a");

		licenseExpiryField.sendKeys(Keys.BACK_SPACE);

		Thread.sleep(1000);

		licenseExpiryField.sendKeys("2030-12-31");

		// Close calendar popup

		Thread.sleep(1000);

		licenseExpiryField.sendKeys(Keys.TAB);

		Thread.sleep(1000);

		// ---------------- Marital Status ----------------

		Thread.sleep(3000);

		// Open dropdown

		maritalStatusDropdown.click();

		Thread.sleep(2000);

		Actions action = new Actions(DriverFactory.getDriver());

		// Select Single

		action.sendKeys(Keys.ARROW_DOWN).pause(500)

				.sendKeys(Keys.ENTER)

				.perform();

		// ---------------- DOB ----------------

		dateOfBirthField.click();

		dateOfBirthField.sendKeys(Keys.CONTROL + "a");

		dateOfBirthField.sendKeys(Keys.BACK_SPACE);

		Thread.sleep(1000);

		dateOfBirthField.sendKeys("1999-10-10");

		// ---------------- Gender ----------------

		Thread.sleep(1000);

		maleGender.click();

		// ---------------- Save Personal Details ----------------

		Thread.sleep(1000);

		personalDetailsSaveBtn.click();

		Thread.sleep(3000);

		// ---------------- Blood Group ----------------

		Thread.sleep(3000);

		// Open Blood Type dropdown

		bloodTypeDropdown.click();

		Thread.sleep(2000);

		// Select using keyboard

		Actions action2 = new Actions(DriverFactory.getDriver());

		// Move to O+

		action2.sendKeys(Keys.ARROW_DOWN).pause(500)

				.sendKeys(Keys.ARROW_DOWN).pause(500)

				.sendKeys(Keys.ARROW_DOWN).pause(500)

				.sendKeys(Keys.ENTER)

				.perform();

		Thread.sleep(2000);

		// Save Blood Type

		customFieldSaveBtn.click();
	}

	// Method : Verify employee edited

	public boolean verifyEmployeeEdited() throws InterruptedException {

		Thread.sleep(2000);

		// Verify DOB

		String dob = dateOfBirthField.getAttribute("value");

		// Verify License Number

		String license = licenseNumberField.getAttribute("value");

		return dob.equals("1999-10-10") && license.equals("MH123456789");

	}

	// Method : Delete employee

	public void deleteEmployee() throws InterruptedException {

		Thread.sleep(2000);

		// Click delete icon

		deleteEmployeeBtn.click();

		Thread.sleep(2000);

		// Confirm delete

		confirmDeleteBtn.click();

		Thread.sleep(2000);

	}

	// Method : Verify employee deleted

	public boolean verifyEmployeeDeleted() throws InterruptedException {

		Thread.sleep(2000);
		return noRecordFound.isDisplayed();

	}

	

}