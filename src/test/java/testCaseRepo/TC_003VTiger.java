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
public class TC_003VTiger extends BaseClass {
@Test(groups={"Smoke","Sanity"})
	public void LE_003() throws EncryptedDocumentException, IOException
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadPage lep=new LeadPage(driver);
		lep.clickOnCreateNewLeadIcon();
		CreateNewLeadPage cnlp=new CreateNewLeadPage(driver);
		String lName = eUtil.getSingleCellDataFromExcel("Leads", 9, 1);
		String company= eUtil.getSingleCellDataFromExcel("Leads", 9, 2);
		String noOfEmps= eUtil.getSingleCellDataFromExcel("Leads", 9, 3);
		String phone= eUtil.getSingleCellDataFromExcel("Leads", 9, 4);
		String email= eUtil.getSingleCellDataFromExcel("Leads", 9, 5);
		String state= eUtil.getSingleCellDataFromExcel("Leads", 9, 6);
		String country= eUtil.getSingleCellDataFromExcel("Leads", 9, 7);
		
		cnlp.createNewLead(lName, company, noOfEmps, phone, email, state, country);
		
	}
@Test
public void m2()
{
	System.out.println("hi");
	
}
}
