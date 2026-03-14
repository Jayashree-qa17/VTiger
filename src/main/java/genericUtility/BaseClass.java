package genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import objectRepo.HomePage;
import objectRepo.LoginPage;

public class BaseClass 
{  
	public ExcelUtility eUtil=new ExcelUtility();
	public SeleniumUtility sUtil=new SeleniumUtility();
	public PropertiesUtility pUtil=new PropertiesUtility();
	public WebDriver driver;
	public static WebDriver sDriver;  //used only for listeners

	@BeforeSuite(alwaysRun=true)
	public void bsConfig()
	{
		System.out.println("Create DB Connection");	
	}
	@Parameters("browser")
	@BeforeClass(alwaysRun=true)
	public void bcConfig(@Optional("chrome")String Browser) throws IOException
	{  
		if(Browser.equals("chrome"))
			{
		     driver=new ChromeDriver();
		    }
		else if(Browser.equals("edge"))
		  {
	     driver=new EdgeDriver();
	       }
		else if(Browser.equals("firefox"))
		  {
	     driver=new FirefoxDriver();
	       }
		else if(Browser.equals("safari"))
		  {
	     driver=new SafariDriver();
	       }
		else 
			{
			driver=new ChromeDriver();
			}
		sDriver=driver;
		sUtil.maximizeWindow(driver);
		sUtil.implicitWait(driver, 15);
		String URL= pUtil.getDataFromProperties("url");
		sUtil.accessApplication(driver, URL );
		System.out.println("Browser launched succesfully");
	}
	
	@BeforeMethod(alwaysRun=true)
	public void bmCongig() throws IOException
	{  
		String UN=pUtil.getDataFromProperties("username");
	    String PWD=pUtil.getDataFromProperties("password");
		LoginPage lp=new LoginPage(driver);
		lp.loginToApplication(UN, PWD);
		System.out.println("Login done succesfully");
	}
	
	@AfterMethod(alwaysRun=true)
	public void amConfig()
	{
		HomePage hp=new HomePage(driver);
		hp.logOutOperation(driver);
		System.out.println("Logout done succesfully");
	}
	
	@AfterClass(alwaysRun=true)
	public void acConfig()
	{
	  driver.quit();
	  System.out.println("Browser closed succesfully");
	}
	
	@AfterSuite(alwaysRun=true)
	public void asCongig()
	{
		System.out.println("DB Connection closed");
	}
	
}
