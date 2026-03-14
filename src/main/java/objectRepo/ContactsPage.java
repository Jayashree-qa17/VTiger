package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * This is a Contacts page POM Class
 * @author jayashree
 * @version 26-02-13
 */

public class ContactsPage
{
// Locating WebElement	
  @FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
  private WebElement createNewContactIcon;
 
//Initializing Webelement 
  public ContactsPage(WebDriver driver )
  {
  	PageFactory.initElements(driver, this);
  }
  
//Public getters
  public WebElement getCreateNewContactIcon() {
	return createNewContactIcon;
  }
 
  /**
   * This is a business library to click on create Contact icon
   */
 
  public void clickOnCreateNewContactIcon()
  {
	  getCreateNewContactIcon().click(); 
  }
  

}


