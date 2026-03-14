package testCaseRepo;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;
import objectRepo.LoginPage;

public class DataProviderPractice 
{
    @Test(dataProvider="loginData")
	public void loginTest(String UN,String PWD) throws IOException, InterruptedException
	{
		PropertiesUtility pUtil=new PropertiesUtility();
		SeleniumUtility sUtil=new SeleniumUtility();
		WebDriver driver=new ChromeDriver();
		sUtil.maximizeWindow(driver);
		sUtil.implicitWait(driver, 20);
		
		String URL = pUtil.getDataFromProperties("url");
		sUtil.accessApplication(driver, URL);
		LoginPage lp=new LoginPage(driver);
//      String UN= pUtil.getDataFromProperties("username");
//      String PWD=pUtil.getDataFromProperties("password");
		lp.loginToApplication(UN, PWD);
		Thread.sleep(3000);
        driver.close();	
	}
    @DataProvider(name="loginData")
    public Object[][] getData()
    {
    	  Object[][] obj= {{"admin", "admin"},{"admin123", "admin354"}};
    	  return obj;
    }
}
