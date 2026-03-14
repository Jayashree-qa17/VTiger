package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

/** This a generic class which stores the functionality from java library
 * @author jayashree
 * @version 26-2-9
 */

public class JavaUtility
{	
	/**
	 * This is genereic method to calendar details
	 * @param pattern
	 * @return String
	 */
	public String getCalenderDetails(String pattern)
		{
			Calendar cal=Calendar.getInstance();
			Date d=cal.getTime();
			SimpleDateFormat sdf=new SimpleDateFormat(pattern);
			String value = sdf.format(d);
			return value;	
		}
	
	/**
	 * This is a generic method to create random number
	 * @param bound
	 * @return int
	 */
	public int generateRandomNumber(int bound)
	{
		Random r=new Random();
		int num=r.nextInt(bound);
		return num;
		
	}
	
	
}
