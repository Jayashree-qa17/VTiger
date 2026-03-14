package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * This is a CreateNewContact page POM class
 * @author jayashree
 * @version 26-02-13
 */

public class CreateNewContactPage 
{
 // locating Webelements
  @FindBy(xpath="//input[@name='firstname']")
  private WebElement firstNameTextField;
  
  @FindBy(xpath="//input[@name='lastname']")
  private WebElement lastNameTextField;
  
  @FindBy(id="title")
  private WebElement titleTextField;
  
  @FindBy(id="department")
  private WebElement departmentTextField;
  
  @FindBy(id="email")
  private WebElement emailTextField;
  
  @FindBy(id="mobile")
  private WebElement mobileTextField;
  
  @FindBy(id="mailingcity")
  private WebElement mailingCityTextField;
  
  @FindBy(id="mailingstate")
  private WebElement mailingStateTextField;
  
  @FindBy(id="mailingcountry")
  private WebElement mailingCountryTextField;
  
  @FindBy(xpath="//input[@title='Save [Alt+S]']")
  private WebElement saveButton;


  // Initializing the webelements
  public CreateNewContactPage(WebDriver driver)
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

  public WebElement getTitleTextField() {
	return titleTextField;
  }

  public WebElement getDepartmentTextField() {
	return departmentTextField;
  }

  public WebElement getEmailTextField() {
	return emailTextField;
  }

  public WebElement getMobileTextField() {
	return mobileTextField;
  }

  public WebElement getMailingCityTextField() {
	return mailingCityTextField;
  }

  public WebElement getMailingStateTextField() {
	return mailingStateTextField;
  }

  public WebElement getMailingCountryTextField() {
	return mailingCountryTextField;
  }
  
  public WebElement getSaveButton() {
		return saveButton;
	}
  
  //user defined methods
  
  /**
   * This is a business library to create new contact
   * @param fName
   * @param lName
   * @param title
   */
  public void createNewContact(String fName, String lName,String title)
  {
	  getFirstNameTextField().sendKeys(fName);
	  getLastNameTextField().sendKeys(lName);
	  getTitleTextField().sendKeys(title);
	  getSaveButton().click();  
  }
  
  /**
   * This is a business library to create new contact
   * @param lName
   * @param department
   * @param email
   * @param mobile
   */
  public void createNewContact(String lName,String department,String email, String mobile)
  {
	  getLastNameTextField().sendKeys(lName);
	  getDepartmentTextField().sendKeys(department);
	  getEmailTextField().sendKeys(email);
	  getMobileTextField().sendKeys(mobile);
	  getSaveButton().click();
  }
  /**
   * This is a business library to create new contact
   * @param lName
   * @param department
   * @param email
   * @param mailingCity
   * @param mailingState
   * @param mailingCountry
   */
  
  public void createNewContact(String lName,String department,String email,String mailingCity,String mailingState, String mailingCountry)
  {
	  getLastNameTextField().sendKeys(lName);
	  getDepartmentTextField().sendKeys(department);
	  getEmailTextField().sendKeys(email);
	  getMailingCityTextField().sendKeys(mailingCity);
	  getMailingStateTextField().sendKeys(mailingState);
	  getMailingCountryTextField().sendKeys(mailingCountry);
	  getSaveButton().click();
  }
  
}
