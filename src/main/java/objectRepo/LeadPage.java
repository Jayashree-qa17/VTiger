package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * This is a LeadPage POM Class
 * @author jayashree
 * @version 26-2-12
 */

public class LeadPage 
{
  //Locating Webelement
  @FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']") 
  private WebElement createNewLeadIcon;
  
  //Initializing the WebElements
  public  LeadPage(WebDriver driver)
  {
	 PageFactory.initElements(driver, this); 
  }
  
  
  //Public getters
  public WebElement getCreateNewLeadIcon()
  {
	return createNewLeadIcon;
  }
  
  /**
   * This is a business library to click on Create New Lead icon
   */
  public void clickOnCreateNewLeadIcon()
  {
	  getCreateNewLeadIcon().click();
  }
 
}
