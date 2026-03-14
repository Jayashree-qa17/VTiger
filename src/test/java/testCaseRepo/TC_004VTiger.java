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
public class TC_004VTiger  extends BaseClass
{
@Test(groups={"Regression"})
  public void CON_001() throws EncryptedDocumentException, IOException
   {
	HomePage hp=new HomePage(driver);
	hp.clickOnContactsmenu();
	ContactsPage cp=new ContactsPage(driver);
	cp.clickOnCreateNewContactIcon();
	CreateNewContactPage cncp=new CreateNewContactPage(driver);
	String fName = eUtil.getSingleCellDataFromExcel("Contacts", 1, 1);
	String lName = eUtil.getSingleCellDataFromExcel("Contacts", 1, 2);
	String title = eUtil.getSingleCellDataFromExcel("Contacts", 1, 3);
	
	cncp.createNewContact(fName, lName, title);
	
   }
}
