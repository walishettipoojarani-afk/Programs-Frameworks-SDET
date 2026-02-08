package TestNGClass;

import org.testng.annotations.Test;

public class GroupClass2 
{
	@Test(priority=1,groups= {"regression"})
	void signin()
	{
		System.out.println("This is signin....");
	}
	
	@Test(priority=2,groups= {"regression"})
	void searchsignin()
	{
		System.out.println("This is to search in signin....");
	}
	
	@Test(priority=3,groups= {"regression"})
	void advsearchsignin()
	{
		System.out.println("This is advance search in signin....");
	}
}
