package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreateNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadPage;

@Listeners(genericUtility.ListernersImplementation.class)
public class TC_001VTiger2practice extends BaseClass 
{
	@Test(groups= {"Regression","Sanity"})
   public void LE_001() throws EncryptedDocumentException, IOException
   {
	   HomePage hp=new HomePage(driver);
	   hp.clickOnLeadsMenu();
	   LeadPage lep=new LeadPage(driver);
	   lep.clickOnCreateNewLeadIcon();
	   Assert.fail();
	   String fName= eUtil.getSingleCellDataFromExcel("Leads", 1, 1);
	   String lName = eUtil.getSingleCellDataFromExcel("Leads", 1, 2);
	   String company = eUtil.getSingleCellDataFromExcel("Leads", 1, 3);
	   CreateNewLeadPage cnlp=new CreateNewLeadPage(driver);
	   cnlp.createNewLead(fName, lName, company);
  
   }
}
