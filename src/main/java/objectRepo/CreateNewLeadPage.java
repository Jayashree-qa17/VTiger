package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;
/**
 * This is NewLeadPage POM class
 * @author jayashree
 * @version 26-02-12
 */

public class CreateNewLeadPage 
{
// Locating Webelements	
 @FindBy(xpath="//input[@name='firstname']") 
 private WebElement firstNameTextField;
 
 @FindBy(xpath="//input[@name='lastname']")
 private WebElement lastNameTextField;
 
 @FindBy(xpath="//input[@name='company']")
 private WebElement companyTextField;
 
 @FindBy(id="designation")
 private WebElement titleTextField;
 
 @FindBy(xpath="//select[@name='leadsource']")
 private WebElement leadSourceDropdown;
 
 @FindBy(xpath="//input[@name='noofemployees']")
 private WebElement noOfEmployeesTextField;
 
 @FindBy(xpath="//input[@name='phone']")
 private WebElement phoneTextField;
 
 @FindBy(xpath="//input[@name='email']")
 private WebElement emailTextField;
 
 @FindBy(id="state")
 private WebElement stateTextField;
 
 @FindBy(id="country")
 private WebElement countryTextField;
 
 @FindBy(xpath="//input[@title='Save [Alt+S]']")
 private WebElement saveButton;
 
 

 // Initializing the Webelements
 public CreateNewLeadPage(WebDriver driver)
 {
	 PageFactory.initElements(driver, this);
 }


//Public getters
 public WebElement getFirstNameTextField() {
	return firstNameTextField;
 }

 public WebElement getLastNameTextField() {
	return lastNameTextField;
 }

 public WebElement getCompanyTextField() {
	return companyTextField;
 }

 public WebElement getTitleTextField() {
	return titleTextField;
 }

 public WebElement getLeadSourceDropdown() {
	return leadSourceDropdown;
 }

 public WebElement getNoOfEmployeesTextField() {
	return noOfEmployeesTextField;
 }

 public WebElement getPhoneTextField() {
	return phoneTextField;
 }

 public WebElement getEmailTextField() {
	return emailTextField;
 }

 public WebElement getStateTextField() {
	return stateTextField;
 }

 public WebElement getCountryTextField() {
	return countryTextField;
 }

 public WebElement getSaveButton() {
	return saveButton;
 }
 /**
  * This is business library to create a New lead
  * @param fName
  * @param lName
  * @param company
  */
 
 public void createNewLead(String fName,String lName,String company)
 {
	 getFirstNameTextField().sendKeys(fName);
	 getLastNameTextField().sendKeys(lName);
	 getCompanyTextField().sendKeys(company);
	 getSaveButton().click();
 }
 /**
  * This is a business library to create a New lead page
  * @param lName
  * @param company
  * @param title
  * @param leadSource
  * @param noOfEmp
  */
 
 public void createNewLead(String lName, String company, String title, String leadSource,String noOfEmps )
 {
	 getLastNameTextField().sendKeys(lName);
	 getCompanyTextField().sendKeys(company);
	 getTitleTextField().sendKeys(title);
	 SeleniumUtility sUtil=new SeleniumUtility();
	 sUtil.selectOptionByValue(getLeadSourceDropdown(), leadSource);
	 getNoOfEmployeesTextField().sendKeys(noOfEmps);
	 getSaveButton().click();
 }
 /**
  * This is a business library to create a new lead
  * @param lName
  * @param company
  * @param noOfEmp
  * @param phone
  * @param email
  * @param state
  * @param country
  */
 
 public void createNewLead(String lName, String company, String noOfEmps,String phone, String email,String state, String country )
 {
	 getLastNameTextField().sendKeys(lName);
	 getCompanyTextField().sendKeys(company);
	 getNoOfEmployeesTextField().sendKeys(noOfEmps);
	 getPhoneTextField().sendKeys(phone);
	 getEmailTextField().sendKeys(email);
	 getStateTextField().sendKeys(state);
	 getCountryTextField().sendKeys(country);
	 getSaveButton().click();
 }
 

}