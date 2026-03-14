package Practice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestNGSoftAssertion 
{
@Test	
 public void strictLevelSoftComparisionSoftAsserion()
 {
	 String expectedFood="Benne dosa";
	 String actualFood="Benne dosa";
	 System.out.println("Strict level soft assertion starts ");
	 SoftAssert s=new SoftAssert();
	 s.assertEquals(actualFood, expectedFood); //Test case fails
//	 s.assertTrue(actualFood.contains(expectedFood)); // Test case fails
//	 s.assertFalse(actualFood.contains(expectedFood)); //Testcase pass
	 System.out.println("Strict level soft assertion ends ");
	 s.assertAll();// without this even if the test case fails it will throw pass only
 }
@Test
public void containsLevelSoftComparisionSoftAsserion()
{
	 String expectedMovie="Avatar";
	 String actualMovie="Avatar 2";
	 System.out.println("Contains level soft assertion starts ");
	 SoftAssert s=new SoftAssert();
//	 s.assertEquals(expectedMovie, actualMovie); //Test case fails
	 s.assertTrue(actualMovie.contains(expectedMovie)); // Test case pass
//	 s.assertFalse(actualFood.contains(expectedFood)); //Testcase pass
	 System.out.println("Contains level soft assertion ends ");
	 s.assertAll();// without this even if the test case fails it will throw pass only and  any lines after this will not executable
}


}
