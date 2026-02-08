package testCases;

import org.testng.Assert;

import org.testng.annotations.Test;

import pageObjects.HeaderValidationLoginPage;
import pageObjects.LoginPage;
import testBase.BaseTest;
import utilities.DataProviders;

public class TC03_LoginWithDDT extends BaseTest
{
//dataProvider attribute mentioned with name LoginData and this class exist in some other package(utility)
//to fetch dataProvider data from other package we use dataProviderClass attribute = class name(this is kind of class location)
	
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups= {"Sanity","Regression","Master"})
	public void loginwithDDT(String email, String password, String expres)
	{
		LoginPage loginddt = new LoginPage(driver);
		loginddt.clearEmail();
		loginddt.clearPass();
		loginddt.enterEmail(email);
		loginddt.enterPassword(password);
		loginddt.clickLogin();
		
		
		HeaderValidationLoginPage validation = new HeaderValidationLoginPage(driver);
		boolean target = validation.verifyHeader();
		
		//valid data -> login success -> passed TC -> logout
		//valid data -> login unsuccess -> failed TC
		//invalid data -> login success -> failed TC -> logout
		//invalid data -> login unsuccess -> passed TC
		
		if(expres.equalsIgnoreCase("Valid")) 
		{
			if((target==true))
			{
				loginddt.clickSingnOut();
				Assert.assertTrue(true);
			}
			else
			{	
				Assert.assertTrue(false);
			}
		}
		
		if(expres.equalsIgnoreCase("Invalid"))
		{
			if(target==true)
			{
				loginddt.clickSingnOut();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}	
		}
	}
}
