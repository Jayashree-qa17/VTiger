package Practice;

import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class TestNGAttributesPractice 
{ 
	@Test(priority=-1,dependsOnMethods={"deleteUser"})
    public void createUser()
    {
	 System.out.println("user created"); 
	 }
	
	@Test(priority=1,invocationCount=0)// we case use enabled =false/@Ignore annotation before @Test to ignore the test case
    public void modifyUser()
    {
	 System.out.println("user modified"); 
	 }
	
	@Test(priority=2)
    public void deleteUser()
    {
//	 Assert.fail(); // forcefully stop the execution
	 System.out.println("user deleted"); 
	}
}
