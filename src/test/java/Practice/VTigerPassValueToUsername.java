package Practice;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;

public class VTigerPassValueToUsername {

	public static void main(String[] args) throws IOException 
	{
		SeleniumUtility sUtil=new SeleniumUtility();
		PropertiesUtility pUtil=new PropertiesUtility();
		WebDriver driver=new ChromeDriver();
		String URL=pUtil.getDataFromProperties("url");
		String UN=pUtil.getDataFromProperties("username");
		sUtil.accessApplication(driver, URL);
		sUtil.implicitWait(driver, 15);
		sUtil.maximizeWindow(driver);
		WebElement usernameTF=driver.findElement(By.xpath("//input[@name='user_name']"));
		usernameTF.sendKeys(UN);
		sUtil.refreshWebpage(driver);
		usernameTF.sendKeys(UN);
	
	}

}
