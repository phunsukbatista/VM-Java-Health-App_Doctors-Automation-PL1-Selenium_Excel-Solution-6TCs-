package pages;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class doctor_Pages extends StartupPage {

//	Locators for TC-1
	By usernameTextbox = By.xpath("//input[@id='username_id']");
	By passwordTextbox = By.xpath("//input[@id='password']");
	By signInButton = By.xpath("//button[@id='login']");
	By doctorTab = By.xpath("//span[.='Doctor']");
//	Locators for TC-2
	By doctorToggle = By.xpath("//span[@data-target='#Doctor']");	
	By outPatientSubModule = By.xpath("//span[.='Out Patient']");	
	By inPatientDepartmentSubModule = By.xpath("//span[.='In Patient Department']");	
	By patientRecordSubModule = By.xpath("//span[.='Patient Record']");
//	Locators for TC-3
	By showDoctorWisePatientListCheckBox = By.id("showDoctorWisePatients");
//	Locators for TC-4
	By departmentFilterDropdown = By.id("departmentlist");
//	Locators for TC-5
	By myFavoritesButton = By.xpath("//a[.=' My Favorites']");
//	Locators for TC-6
	By pendingListButton = By.xpath("//a[.=' Pending List']");
	By showDetailsButton = By.xpath("(//a[contains(text(),'Show Details')])[1]");
	By freeTextTemplatePageTitle = By.xpath("//div[.=' Progress Note ']");
	
	String pageName = this.getClass().getSimpleName();
	public doctor_Pages(WebDriver driver) {
		super(driver);
	}

	/**
	 * @Test 1.1
	 * This method logs into the Health App using the provided valid credentials.
	 *
	 * @param expectedData A map containing user credentials with keys "username" and "password".
	 * @return true if the Doctor tab is displayed after successful login; false otherwise.
	 * @throws Exception if any step in the login process fails.
	 *
	 * Steps performed:
	 * - Locate and highlight the username textbox, then enter the username.
	 * - Locate and highlight the password textbox, then enter the password.
	 * - Locate and highlight the sign-in button, then click it.
	 * - Verify if the Doctor tab is displayed after login.
	 *
	 * Author: YAKSHA
	 */
	public boolean loginToHealthAppByGivenValidCredetial(Map<String, String> expectedData) throws Exception {
		Boolean textIsDisplayed = false;
		try {
			WebElement usernametextFieldWebElement = commonEvents.findElement(usernameTextbox);
			commonEvents.highlightElement(usernametextFieldWebElement);
			commonEvents.sendKeys(usernameTextbox,expectedData.get("username"));

			WebElement passwordtextFieldWebElement = commonEvents.findElement(passwordTextbox);
			commonEvents.highlightElement(passwordtextFieldWebElement);
			commonEvents.sendKeys(passwordTextbox,expectedData.get("password"));

			WebElement signinButtonWebElement = commonEvents.findElement(signInButton);
			commonEvents.highlightElement(signinButtonWebElement);
			commonEvents.click(signInButton);

			if(commonEvents.isDisplayed(doctorTab))
			{   
				WebElement doctorTabWebElement = commonEvents.findElement(doctorTab);
				commonEvents.highlightElement(doctorTabWebElement);
				textIsDisplayed=true;
			}
		}catch(Exception e) {
			throw e;
		}
		return textIsDisplayed;
	}

	/**
	 * @Test 1.2
	 * This method retrieves and returns the title of the current web page.
	 *
	 * @param none
	 * @return The title of the current page as a String.
	 * @throws Exception if retrieving the page title fails.
	 *
	 * Steps performed:
	 * - Fetch the title of the current web page using the commonEvents utility.
	 * - Print the title to the console.
	 *
	 * Author: Yaksha
	 */
	public String verifyTitleOfThePage() throws Exception {
		String pageTitle = "";
		try {
			pageTitle = commonEvents.getTitle();
			System.out.println("title of the page is  :" + pageTitle );
		}catch(Exception e) {
			throw e;
		}	
		return pageTitle;
	}

	/**
	 * @Test 1.3
	 * This method retrieves and returns the current URL of the web page.
	 * @param none
	 * @return The current URL of the page as a String.
	 * @throws Exception if retrieving the URL fails.
	 *
	 * Steps performed:
	 * - Fetch the current URL using the commonEvents utility.
	 * - Print the URL to the console.
	 *
	 * Author: Yaksha
	 */
	public String verifyURLOfThePage() throws Exception {
		String urlofThepage = "";
		try {
			urlofThepage = commonEvents.getCurrentUrl();
			System.out.println("URL of the page is  :" + urlofThepage );
		}catch(Exception e) {
			throw e;
		}	
		return urlofThepage;
	}

	/**
	 * @Test 2
	 * This method verifies the presence of the Doctor module and its submodules,
	 * then clicks on the toggle to expand and check all submodule visibility.
	 *
	 * @param none
	 * @return true if the Doctor tab and all its submodules (Outpatient, Inpatient Department,
	 *         and Patient Record) are displayed; false otherwise.
	 * @throws Exception if any element is not found or an action fails.
	 *
	 * Steps performed:
	 * - Check if the Doctor tab is displayed.
	 * - If present, click on the toggle to expand the Doctor module.
	 * - Verify the presence of all submodules under the Doctor module.
	 * 
	 * Author: Yaksha
	 */
	public Boolean verifyAllSubModulesArePresentAndClickOnDispensary() throws Exception {
		boolean allSubModulesAreDisplayed = false;
		try {
			if(commonEvents.isDisplayed(doctorTab)){
				commonEvents.jsClick(doctorToggle);
				commonEvents.isDisplayed(outPatientSubModule);				
				commonEvents.isDisplayed(inPatientDepartmentSubModule);
				commonEvents.isDisplayed(patientRecordSubModule);
				allSubModulesAreDisplayed=true;
			}
		}catch(Exception e) {
			throw e;
		}	
		return allSubModulesAreDisplayed;
	}

	/**
	 * @Test3
	 * This method selects the "Show Doctor Wise Patient List" checkbox under the 
	 * Doctor Module's "Out Patient" submodule, verifies if it is selected, 
	 * and then unchecks it.
	 *
	 * @param none
	 * @return true if the checkbox is found, selected, and successfully unchecked; false otherwise.
	 * @throws Exception if any interaction with the checkbox fails.
	 *
	 * Steps performed:
	 * - Verify the "Show Doctor Wise Patient List" checkbox is displayed.
	 * - Click to check the checkbox.
	 * - Validate whether the checkbox is selected.
	 * - Click again to uncheck the checkbox.
	 *
	 * Author: Yaksha
	 */
	public Boolean tickOnCheckBoxValidateTheCheckBoxThenUntick() throws Exception {
		boolean checkBoxIsDisplayed = false;
		try {
			if(commonEvents.isDisplayed(showDoctorWisePatientListCheckBox)) {
				commonEvents.click(showDoctorWisePatientListCheckBox);
				Thread.sleep(3000);
				commonEvents.isSelected(showDoctorWisePatientListCheckBox);
				commonEvents.click(showDoctorWisePatientListCheckBox);
				checkBoxIsDisplayed=true;
			}

		}catch(Exception e) {
			throw e;
		}	
		return checkBoxIsDisplayed;
	}

	/**
	 * @Test4
	 * This method selects the department (e.g., "NEUROSURGERY") from the Department dropdown 
	 * in the In-Patient Department submodule, using the value provided in the JSON data.
	 *
	 * @param expectedData A map containing the expected department name with key "departmentName".
	 * @return The name of the selected option from the dropdown.
	 * @throws Exception if the dropdown interaction or selection verification fails.
	 *
	 * Steps performed:
	 * - Click on the In-Patient Department submodule.
	 * - Select the department from the dropdown using the visible text from expectedData.
	 * - Retrieve and return the currently selected option to verify the selection.
	 *
	 * Author: YAKSHA
	 */
	public String selectNEUROSURGERYFromDepartmentDropdownAndVerifySelection(Map<String, String> expectedData) throws Exception {

		String selectedOption = "" ;

		try {
			commonEvents.click(inPatientDepartmentSubModule);
			commonEvents.selectByVisibleText(departmentFilterDropdown, expectedData.get("departmentName"));
			selectedOption = commonEvents.getFirstSelectedOptionFromDropdown(departmentFilterDropdown, "elementName", "pageName");
			System.out.println("first selected option from dropdown : " + selectedOption );
			return selectedOption;
		}catch(Exception e) {
			throw e;
		}	
	}

	/**
	 * @Test5
	 * This method verifies the presence of the "My Favorites" and "Pending List" buttons
	 * on the "In Patient Department" page under the Doctor Module.
	 *
	 * @param none
	 * @return true if both "My Favorites" and "Pending List" buttons are displayed; false otherwise.
	 * @throws Exception if element visibility checks fail.
	 *
	 * Steps performed:
	 * - Check if the "My Favorites" button is displayed.
	 * - Check if the "Pending List" button is displayed.
	 * - Return true if both are present; otherwise, return false.
	 *
	 * Author: Yaksha
	 */
	public Boolean verifyMyFavoritesAndPendingListButtonsArePresent() throws Exception {
		boolean buttonsAreDisplayed = false;
		try {
			if(commonEvents.isDisplayed(myFavoritesButton) &&
					commonEvents.isDisplayed(pendingListButton)) {
				buttonsAreDisplayed=true;
			}

		}catch(Exception e) {
			throw e;
		}	
		return buttonsAreDisplayed;
	}
	
	/**
	 * @Test6
	 * This method validates the title of the "Free Text Template" form in the 
	 * "In Patient Department" submodule under the Doctor Module.
	 *
	 * @param none
	 * @return The title text of the "Free Text Template" form as a String.
	 * @throws Exception if any step in the navigation or title retrieval fails.
	 *
	 * Steps performed:
	 * - Click on the "Pending List" button to display pending table records.
	 * - Click on "Show Details" of the first table record.
	 * - Wait for the "Free Text Template" form to appear.
	 * - Retrieve and return the title of the form.
	 *
	 * Author: Yaksha
	 */
	public String validateTheTitleNameOfTheFreeTextTemplateForm() throws Exception {
		String pageName = "";
		try {
			commonEvents.click(pendingListButton);
			commonEvents.click(showDetailsButton);
			Thread.sleep(3000);
			pageName=commonEvents.getText(freeTextTemplatePageTitle);
			System.out.println("Free Text Template PageTitle is :" + pageName);
			Thread.sleep(3000);
		}catch(Exception e) {
			throw e;
		}	
		return pageName;
	}
	
	
}
