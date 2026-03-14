package Practice;

import genericUtility.JavaUtility;

public class JavaUtilityPractice {

	public static void main(String[] args) 
	{
		 JavaUtility jUtil=new JavaUtility();
		 
		 //1. Getting Calender details using the generic method created
		 String value1 = jUtil.getCalenderDetails("dd-mm-YYYY");
		 System.out.println(value1);
		 String value2 = jUtil.getCalenderDetails("dd-mm-YYYY hh-mm-ss");
		 System.out.println(value2);
		 
		 //2. getting random number using the generic method created
		// we will use this to do unique registration by concatenating this with details while checking the application
		 int randomNumber = jUtil.generateRandomNumber(1000);
		 System.out.println(randomNumber);
	}

}
