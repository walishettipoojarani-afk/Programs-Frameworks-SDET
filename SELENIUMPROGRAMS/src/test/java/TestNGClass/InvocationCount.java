package TestNGClass;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class InvocationCount 
{
	@Test(invocationCount=5)//how many times this method should run/execute
	public void invocationTest()
	{
		System.out.println("This is to check the invocation counts....");
	}
	
	@AfterMethod
	public void count(ITestResult result)
	{
	//this will give total count 	
		int invocationCount = result.getMethod().getInvocationCount();
		System.out.println("Invocation Count: " + invocationCount);
	//this will give current count like 1, 2, 3....		
		int currentInvocationCount = result.getMethod().getCurrentInvocationCount();
		System.out.println("Current Invocation Count: " + currentInvocationCount);
	}
}

//Output 
/* 
This is to check the invocation counts....
Invocation Count5
Current Invocation Count:1
This is to check the invocation counts....
Invocation Count5
Current Invocation Count:2
This is to check the invocation counts....
Invocation Count5
Current Invocation Count:3
*/