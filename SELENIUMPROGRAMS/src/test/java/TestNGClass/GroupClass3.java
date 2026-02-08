package TestNGClass;

import org.testng.annotations.Test;

public class GroupClass3 
{
	@Test(priority=1,groups= {"sanity"})
	void register()
	{
		System.out.println("This is register....");
	}
	
	@Test(priority=2,groups= {"sanity"})
	void searchreg()
	{
		System.out.println("This is to search in register....");
	}
	
	@Test(priority=3,groups= {"sanity"})
	void advsearchreg()
	{
		System.out.println("This is advance search in register....");
	}
}
