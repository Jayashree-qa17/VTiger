package Practice;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class TestNGAnnotationPractice {
	@BeforeSuite
	public void bsConfig()
	{
		System.out.println("Before suite executed");	
	}
	@BeforeClass
	public void bcConfig()
	{
		System.out.println("Before class executed");	
	}
	@BeforeMethod
	public void bmConfig()
	{
		System.out.println("Before method executed");	
	}
	@AfterMethod
	public void amConfig()
	{
		System.out.println("After method executed");	
	}
	@AfterClass
	public void acConfig()
	{
		System.out.println("After class executed");	
	}
	@AfterSuite
	public void asConfig()
	{
		System.out.println("After suite executed");	
	}
	@Test
	public void m1()
	{
		System.out.println("test-1 executed");
	}
	@Test
	public void m2()
	{
		System.out.println("test-2 executed");
	}

}
