package Practice;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;

public class PropertiesFileFetchAndWriteUsingMethods 
{
	public static void main (String[]args) throws IOException
	{
		//1. getting the date from the properties file
		PropertiesUtility prop=new PropertiesUtility();
		String URL = prop.getDataFromProperties("URL");
		String UN = prop.getDataFromProperties("Username");
		String PW = prop.getDataFromProperties("Password");
		String email = prop.getDataFromProperties("email");
		
		System.out.println("details fetched from the properties file");
		System.out.println(URL+"\n"+UN+"\n"+PW+"\n"+email);
		
		//2. Login to dempapps application
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(UN);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(PW);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//3. writing data to properties file
		prop.writeDataToProperties("email", "robin@gmail.com", "email updated");
		//4. if duplicates keys added  recent on  will get added
		prop.writeDataToProperties("email", "jaya@gmail.com", "email updated");	
	}

}
