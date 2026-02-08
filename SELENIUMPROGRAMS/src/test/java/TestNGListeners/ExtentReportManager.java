package TestNGListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener
{
	public ExtentSparkReporter sparkReporter; //It will help in how the UI should look
    public ExtentReports extent; //it will help to get all common info of project
    public ExtentTest test; //it will help creating test entries and update status in report 
    
	public void onTestStart(ITestResult result) 
	{
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/myReport.html");
		sparkReporter.config().setDocumentTitle("Automation Report");
		sparkReporter.config().setReportName("Functional Testing");
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter); //attach extent report to sparkreporter
		extent.setSystemInfo("Browser", "Chrome");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Tester", "POIUYT");
	}
	
	public void onTestSuccess(ITestResult result)
	{
		test = extent.createTest(result.getName()); //creating new entry in report
		test.log(Status.PASS, "The PASSED test case is: " + result.getName()); //updating status in report
	}
	
	public void onTestFailure(ITestResult result)
	{
		test = extent.createTest(result.getName());
		test.log(Status.FAIL, "The FAILED test case is: " + result.getName());
		test.log(Status.FAIL, "Test case FAILED Bcoz of: " + result.getThrowable());
	}
	
	public void onTestSkipped(ITestResult result)
	{
		test = extent.createTest(result.getName());
		test.log(Status.SKIP, "The SKIPPED test cases is: " + result.getName());
	}
	
//mandatory method	
	public void onFinish(ITestContext context)
	{
		extent.flush(); //whatever the logs is created this flush method will update everything in report at the end final step 
		//flushes all logs/status/updates to the report 
	}
}
