package TestNGClass;

import org.testng.annotations.Test;

public class GroupClass1 
{
	@Test(priority=1,groups= {"sanity","regression","functional"})
	void login()
	{
		System.out.println("This is login....");
	}
	
	@Test(priority=2,groups= {"sanity","regression","functional"})
	void search()
	{
		System.out.println("This is to search....");
	}
	
	@Test(priority=3,groups= {"sanity","regression","functional"})
	void advsearch()
	{
		System.out.println("This is advance search....");
	}
}
