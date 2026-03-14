package Practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.ExcelUtility;
import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;
import objectRepo.CreateNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadPage;
import objectRepo.LoginPage;

public class PerformOpertionsUsingPomClass {

	public static void main(String[] args) throws IOException {
		SeleniumUtility sUtil=new SeleniumUtility();
		PropertiesUtility pUtil=new PropertiesUtility();
		ExcelUtility eUtil=new ExcelUtility();
		WebDriver driver=new ChromeDriver();
		
		//Fetching properties from properties file
		String URL=pUtil.getDataFromProperties("url");
		String UN=pUtil.getDataFromProperties("username");
		String PW=pUtil.getDataFromProperties("password");
		
		//Fetching properties from Excel File for first new lead
		String fName=eUtil.getSingleCellDataFromExcel("Leads", 1, 1);
		String lName=eUtil.getSingleCellDataFromExcel("Leads", 1, 2);
		String title=eUtil.getSingleCellDataFromExcel("Leads", 1, 3);
		
		//1. Perform login using LoginPage POM Class
		sUtil.accessApplication(driver, URL);
		LoginPage lp=new LoginPage(driver);
		lp.loginToApplication(UN, PW);
		
		//2. Click on LeadsMenu using Homepage Pom class
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		
		//3.Click on create New Lead icon using LeadPage POM Class
		LeadPage leadP=new LeadPage(driver);
		leadP.clickOnCreateNewLeadIcon();
		
		//4. Creating Led(1)
		CreateNewLeadPage cnlP=new CreateNewLeadPage(driver);
		cnlP.createNewLead(fName, lName, title);
		
		
		
	}
}

