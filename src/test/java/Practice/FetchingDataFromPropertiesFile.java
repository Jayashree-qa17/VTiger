package Practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingDataFromPropertiesFile {

	public static void main(String[] args) throws IOException, InterruptedException 
	{
		
	  //1.Creating object of FileInputStream to make a connection between propertiesfile
		FileInputStream fis= new FileInputStream("C:\\Users\\jayas\\OneDrive\\Desktop\\Data.properties.txt");
		
	  //2.To read the data present in the properties file create a empty object of the Properties class
		Properties prop=new Properties();
		prop.load(fis);
		String URL=prop.getProperty("URL");
		String UN=prop.getProperty("Username");
		String PW=prop.getProperty("Password");
		System.out.println(URL);
		System.out.println(UN);
		System.out.println(PW);	
	  
	  //3.launching browser and accessing the  demoappsaplication  and perform login
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get(URL);
		driver.findElement(By.name("username")).sendKeys(UN);
		driver.findElement(By.name("password")).sendKeys(PW);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
	}

}
