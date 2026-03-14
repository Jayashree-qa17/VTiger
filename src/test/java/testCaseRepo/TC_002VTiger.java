package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreateNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadPage;

@Listeners(genericUtility.ListernersImplementation.class)
public class TC_002VTiger extends BaseClass {
	
@Test(groups={"Smoke"})
 public void	 LE_002() throws EncryptedDocumentException, IOException
 {
	HomePage hp=new HomePage(driver); 
	hp.clickOnLeadsMenu();
	LeadPage lep=new LeadPage(driver);
	lep.clickOnCreateNewLeadIcon();
	String lName= eUtil.getSingleCellDataFromExcel("Leads", 5, 1);
	String company= eUtil.getSingleCellDataFromExcel("Leads", 5, 2);
	String title= eUtil.getSingleCellDataFromExcel("Leads", 5, 3);
	String leadSource= eUtil.getSingleCellDataFromExcel("Leads", 5, 4);
	String noOfEmps= eUtil.getSingleCellDataFromExcel("Leads", 5, 5);
	
	CreateNewLeadPage cnlp=new CreateNewLeadPage(driver);
	cnlp.createNewLead(lName,company,title,leadSource,noOfEmps);

 }
@Test
public void m1()
{
	System.out.println("hi");
	
}
}
