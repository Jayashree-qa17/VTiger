package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.ContactsPage;
import objectRepo.CreateNewContactPage;
import objectRepo.HomePage;

@Listeners(genericUtility.ListernersImplementation.class)
public class TC_005VTiger extends BaseClass 
{
	@Test(groups={"Regression"})
   public void CON_002() throws EncryptedDocumentException, IOException
   {
	   HomePage hp=new HomePage(driver);
	   hp.clickOnContactsmenu();
	   ContactsPage cp=new ContactsPage(driver);
	   cp.clickOnCreateNewContactIcon();
	   CreateNewContactPage cncp=new CreateNewContactPage(driver);
	   
	   String  lName= eUtil.getSingleCellDataFromExcel("Contacts", 5, 1);
	   String  department= eUtil.getSingleCellDataFromExcel("Contacts", 5, 2);
	   String  email= eUtil.getSingleCellDataFromExcel("Contacts", 5, 3);
	   String  mobile= eUtil.getSingleCellDataFromExcel("Contacts", 5, 4);
	   
	   cncp.createNewContact(lName, department, email, mobile);
	   
   }
}
