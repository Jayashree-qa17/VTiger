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
public class TC_006VTiger  extends BaseClass
{
@Test(groups= {"Smoke"})
public void CON_003() throws EncryptedDocumentException, IOException
{
	HomePage hp=new HomePage(driver);
	hp.clickOnContactsmenu();
	ContactsPage cp=new ContactsPage(driver);
	cp.clickOnCreateNewContactIcon();
	CreateNewContactPage cncp=new CreateNewContactPage(driver);
	String  lName= eUtil.getSingleCellDataFromExcel("Contacts", 9, 1);
	String  department= eUtil.getSingleCellDataFromExcel("Contacts", 9, 2);
	String  email= eUtil.getSingleCellDataFromExcel("Contacts", 9, 3);
	String  mailingCity= eUtil.getSingleCellDataFromExcel("Contacts", 9, 4);
	String  mailingState= eUtil.getSingleCellDataFromExcel("Contacts", 9, 5);
	String  mailingCountry= eUtil.getSingleCellDataFromExcel("Contacts", 9, 6);
	
	cncp.createNewContact(lName, department, email, mailingCity, mailingState, mailingCountry);
	
}
}
