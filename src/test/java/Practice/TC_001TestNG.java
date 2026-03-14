package Practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;
import objectRepo.CreateNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadPage;
import objectRepo.LoginPage;

public class TC_001TestNG extends BaseClass 
{
	
@Test	
public void creatingNewLead1() throws IOException
{   
//	SeleniumUtility sUtil=new SeleniumUtility();
//	PropertiesUtility pUtil=new PropertiesUtility();
//	ExcelUtility eUtil=new ExcelUtility();
//	WebDriver driver=new ChromeDriver();
//	sUtil.maximizeWindow(driver);
//	sUtil.implicitWait(driver, 15);
//	String URL=pUtil.getDataFromProperties("url");
//	String UN=pUtil.getDataFromProperties("username");
//	String PWD=pUtil.getDataFromProperties("password");
//	sUtil.accessApplication(driver, URL);
//	LoginPage lp=new LoginPage(driver);
//	lp.loginToApplication(UN, PWD);
	HomePage hp=new HomePage(driver);
	hp.clickOnLeadsMenu();
	LeadPage lep=new LeadPage(driver);
	lep.clickOnCreateNewLeadIcon();
	CreateNewLeadPage cnlp=new CreateNewLeadPage(driver);
	String fName=eUtil.getSingleCellDataFromExcel("Leads", 1, 1);
	String lName=eUtil.getSingleCellDataFromExcel("Leads", 1, 2);
	String company=eUtil.getSingleCellDataFromExcel("Leads", 1, 3);
	cnlp.createNewLead(fName, lName, company);
//	

	
}
}
