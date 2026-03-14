package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class SeleniumUtility 
{

 /**
	 * This is generic method to access web application
	 * @param driver
	 * @param url
	 */
    public void accessApplication(WebDriver driver,String url)
    {
	  driver.get(url);
    }
    
   /**
     * This a generic method to maximize the window
     * @param driver
     */
    public void maximizeWindow(WebDriver driver)
    {
    	   driver.manage().window().maximize();
    }
    
    /**
     * This a generic method to provide the implicit wait
     * @param driver
     * @param maxTime
     */
    
    public void implicitWait(WebDriver driver,int maxTime)
    {
     	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
    }
 /**
  * This is a generic method to refresh the webpage   
  * @param driver
  */
    public void refreshWebpage(WebDriver driver)
    {
    	   driver.navigate().refresh();
    }
    
  ////////****** Performing Mouse actions*******/////// 
   
    /**
     * This is generic method to perform mouse hovering operation 
     * @param driver
     * @param element
     */
    
    public void mouseHoveringAction(WebDriver driver,WebElement element)
    {
  	  Actions act=new Actions(driver);
  	  act.moveToElement(element).perform();
    }
    
  /**
   * This is generic method to perform double click operation  
   * @param driver
   * @param element
   */
    public void doubleClickAction(WebDriver driver,WebElement element)
    {
    	  Actions act=new Actions(driver);
    	  act.doubleClick(element).perform();
    }
    
    
        ////////////*******Handling Dropdowns*******/////////////////

    
/**
 * This a generic method to select option in dropdown using index
 * @param dropdownEle
 * @param index
 */
    public void selectOptionByIndex(WebElement dropdownEle, int index)
    {
    	   Select sel=new Select(dropdownEle);
    	   sel.selectByIndex(index);
	}
    
    
 /**
     * This a generic method to select option in dropdown using value attribute
     * @param dropdownEle
     * @param value
     */
    
    public void selectOptionByValue(WebElement dropdownEle, String value)
    {
    	   Select sel=new Select(dropdownEle);
    	   sel.selectByValue(value);
	}
    
  
 /**
  * This a generic method to select option in dropdown using visible text   
  * @param dropdownEle
  * @param visibleText
  */
    
    public void selectOptionByVisibleText(WebElement dropdownEle, String visibleText)
    {
    	   Select sel=new Select(dropdownEle);
    	   sel.selectByVisibleText(visibleText);
	}

     ///////////////*********Handling alert popup*****//////////////////
     
 /**
  * This is a generic method to accept the alert popup   
  * @param driver
  */
    public void acceptAlert(WebDriver driver)
    {
     	driver.switchTo().alert().accept();
    }
    
/**
 * This a generic method to cancel the alert popup    
 * @param driver
 */
    public void cancelAlert(WebDriver driver)
    {
     	driver.switchTo().alert().dismiss();
    }
 
    
    
     ///////////////************* capturing screenshot**********//////////////
    
/**
 * This a generic method to capture screenshot of the webpage    
 * @param driver
 * @param screenshotName
 * @throws IOException
 */
    public String captureScreenshot(WebDriver driver, String screenshotName) throws IOException
    {
    	  TakesScreenshot ts=(TakesScreenshot)driver;
    	  File scr = ts.getScreenshotAs(OutputType.FILE);
    	  File dest=new File(".\\Screenshots\\"+screenshotName+".png");
    	  Files.copy(scr, dest);
    	  return dest.getAbsolutePath();     //used in listerners
    }
}
