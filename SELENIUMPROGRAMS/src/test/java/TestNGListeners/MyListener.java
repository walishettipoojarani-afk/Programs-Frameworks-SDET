package TestNGListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener 
{
	public void onStart(ITestContext context) 
	{
		//This will execute when the execution starts
		System.out.println("Execution started.....");
	}

	public void onTestStart(ITestResult result) 
	{
		//this will execute when the test methods will start
		System.out.println("Test method execution started.....");
	}

	public void onTestSuccess(ITestResult result) 
	{
		//this will execute when test method gets passed
		System.out.println("Test method passed.....");
	}

	public void onTestFailure(ITestResult result) 
	{
		//this will execute when test method gets failed
		System.out.println("Test method failed.....");
	}

	public void onTestSkipped(ITestResult result) 
	{
		//this will execute when test method gets skipped
		System.out.println("Test method skipped.....");
	}

	public void onFinish(ITestContext context) 
	{
		//This will execute when the execution completes
		System.out.println("Execution completed.....");
	}
}
