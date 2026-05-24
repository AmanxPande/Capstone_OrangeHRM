package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BaseClass;
import utilities.DriverFactory;

public class AdminPage extends BaseClass {

	public AdminPage(WebDriver driver) {

		super(driver);

	}

	// Admin menu

	@FindBy(xpath = "//span[text()='Admin']")
	WebElement adminTab;

	// Admin page validation

	@FindBy(xpath = "//h6[text()='Admin']")
	WebElement adminPage;

	// Search username

	@FindBy(xpath = "(//input[contains(@class,'oxd-input')])[2]")
	WebElement username;

	// Search button

	@FindBy(xpath = "//button[@type='submit']")
	WebElement searchBtn;

//======================================================================

	// Add button

	@FindBy(xpath = "//button[normalize-space()='Add']")
	WebElement addBtn;

	// User role dropdown

	@FindBy(xpath = "(//div[contains(@class,'oxd-select-text-input')])[1]")
	WebElement userRoleDropdown;

	// Employee name

	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	WebElement employeeName;

	// Status dropdown
	@FindBy(xpath = "(//div[contains(@class,'oxd-select-text-input')])[2]")
	WebElement statusDropdown;
//
//	@FindBy(xpath = "//span[text()='Enabled']")
//	WebElement enabledStatus;

	// Username field while add/edit

	@FindBy(xpath = "(//input[contains(@class,'oxd-input')])[2]")
	WebElement userName;

	// Password

	@FindBy(xpath = "(//input[@type='password'])[1]")
	WebElement password;

	// Confirm Password

	@FindBy(xpath = "(//input[@type='password'])[2]")
	WebElement confirmPassword;

	// Save

	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement saveBtn;

//======================================================================

	// Edit icon

	@FindBy(xpath = "(//i[contains(@class,'bi-pencil-fill')])[1]")

	WebElement editBtn;

	// Delete icon

	@FindBy(xpath = "(//i[contains(@class,'bi-trash')])[1]")

	WebElement deleteBtn;
	// Confirm delete

	@FindBy(xpath = "//button[normalize-space()='Yes, Delete']")
	WebElement confirmDelete;

//======================================================================

	public void clickAdmin() throws Exception {

		Thread.sleep(2000);

		adminTab.click();

	}

	public boolean verifyAdminPage() throws Exception {

		Thread.sleep(2000);

		return adminPage.isDisplayed();

	}

	public void searchUser(String uname) throws Exception {

		Thread.sleep(2000);

		username.sendKeys(uname);

		Thread.sleep(2000);

		searchBtn.click();

	}

//===============ADD=======================================================

	public void clickAddButton() throws Exception {

		Thread.sleep(2000);

		addBtn.click();

		Thread.sleep(3000);

	}

	public void addUser() throws Exception {

		// User Role

		userRoleDropdown.click();

		Thread.sleep(2000);

		userRoleDropdown.sendKeys(Keys.ARROW_DOWN);
		userRoleDropdown.sendKeys(Keys.ENTER);

		Thread.sleep(2000);

		// Employee Name

		employeeName.sendKeys("Rahul");

		Thread.sleep(3000);

		employeeName.sendKeys(Keys.ARROW_DOWN);

		employeeName.sendKeys(Keys.ENTER);

		// Status

		statusDropdown.click();

		Thread.sleep(2000);

		statusDropdown.sendKeys(Keys.ARROW_DOWN);

		statusDropdown.sendKeys(Keys.ENTER);

		// Click again to move focus to Status dropdown

		// Status

		statusDropdown.click();

		Thread.sleep(2000);

		Thread.sleep(2000);

		// Username

		userName.sendKeys("TestUser12234");

		// Password

		password.sendKeys("Admin@123");

		// Confirm Password

		confirmPassword.sendKeys("Admin@123");

		Thread.sleep(2000);

		// Save

		saveBtn.click();

		Thread.sleep(5000);

	}
//===============EDIT=======================================================

	public void editUser() throws Exception {

		// Go back Admin page

		adminTab.click();

		Thread.sleep(3000);

		// Search created user

		username.clear();
		Thread.sleep(2000);
		username.sendKeys("Admin");

		searchBtn.click();

		Thread.sleep(5000);

		// Click edit icon

		editBtn.click();

		Thread.sleep(5000);

		// Username field inside edit page
		// Use direct locator because old pagefactory field points search textbox

		WebElement editUserName = DriverFactory.getDriver().findElement(

				By.xpath("(//input[contains(@class,'oxd-input')])[2]")

		);
		Thread.sleep(2000);
		editUserName.sendKeys(Keys.CONTROL + "a");

		Thread.sleep(2000);

		editUserName.sendKeys(Keys.BACK_SPACE);

		Thread.sleep(2000);

		editUserName.sendKeys("AdminA1");

		Thread.sleep(2000);

		// Save

		DriverFactory.getDriver().findElement(

				By.xpath("//button[@type='submit']")

		).click();

		Thread.sleep(5000);

	}

//==============DELETE========================================================

	public void deleteUser() throws Exception {

		Thread.sleep(3000);

		// Search updated user

		username.clear();

		Thread.sleep(1000);

		username.sendKeys("AdminA1");

		searchBtn.click();

		Thread.sleep(5000);

		// Delete icon

		deleteBtn.click();

		Thread.sleep(3000);

		// Confirm delete

		confirmDelete.click();

		Thread.sleep(3000);

	}

}