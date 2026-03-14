package Practice;

import org.testng.Assert;
import org.testng.annotations.Test;


public class TestNGHardAssertion 
{
  @Test
  public void strictLevelComparisionHardAssertion()
  {
	  String expectedCity="Mysore";
	  String actualCity="Mysore";
	  System.out.println("strict level assertion starts");
      Assert.assertEquals(actualCity, expectedCity);
	  System.out.println("strict level assertion ends");  
  }
  @Test
  public void containsLevelComparisionHardAssertion()
  {
	  String expectedName="babu";
	  String actualName="Giri babu";
	  System.out.println("contains level assertion starts");
	  Assert.assertTrue(actualName.contains(expectedName)); //test case pass here
//    Assert.assertFalse(actualName.contains(expectedName)); test case fails here
//	  Assert.assertEquals(actualName.contains(expectedName), true); test case pass here
	  System.out.println("contains level assertion ends");  
  }
  
}
