package genericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListernersImplementation implements ITestListener 
{   
	ExtentTest test;
	ExtentReports reports;
	JavaUtility jUtil=new JavaUtility();
	String dateTimeStamp = jUtil.getCalenderDetails("dd-MM-YYYY hh-mm-ss");
	@Override
	public void onTestStart(ITestResult result)
	{
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+" -Test started executing");	
		
	   //Creating a field in extent Reports
	    test=reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+" -test sucessful");	
		
		//Logging the status as PASS
		test.log(Status.PASS, methodName+" -test sucessfully executed");
		}
	

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+" -test failed");
		
		//Logging the status as FAIL
		test.log(Status.FAIL, methodName+" -test failed");
		test.log(Status.INFO, result.getThrowable());
		
		
		//capturing screenshot
		String screenshotname=methodName+" - "+dateTimeStamp;
		SeleniumUtility sUtil=new SeleniumUtility();
		try
		{
			String path = sUtil.captureScreenshot(BaseClass.sDriver, screenshotname);
			
			// Adding screen shot to the report to send to customer since the CaptureScreenshot method return type in selenium utility is String path 
			test.addScreenCaptureFromPath(path);
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+" -test skipped");
		
		//Logging the status as SKIP
		test.log(Status.SKIP, methodName+" -test failed");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
	}

	@Override
	public void onStart(ITestContext context) {
		
		System.out.println(" suite execution started");
		
		//Configure of Extent Reports
		ExtentSparkReporter reporter = new ExtentSparkReporter(".\\Extent Reports\\report-"+dateTimeStamp+".html");
	    reporter.config().setDocumentTitle("Extent Reports");
	    reporter.config().setReportName("VTiger Report");
	    reporter.config().setTheme(Theme.STANDARD);
	    
	    //Generate empty report
	    reports = new ExtentReports();
	    reports.attachReporter(reporter);
	    reports.setSystemInfo("Base URL", "https//localhost:8888/");
	    reports.setSystemInfo("Base Platform", "Windows");
	    reports.setSystemInfo("Base Browser", "Chrome");
	    reports.setSystemInfo("Test Engineer", "Jayashree");
	}

	@Override
	    public void onFinish(ITestContext context) {
		System.out.println(" suite execution finished");
		
		//Flushing the report
		reports.flush();
		
	}

}
