package testCases;

import java.io.IOException;
import org.testng.annotations.Test;
import pageObjects.LoginPage;
import testBase.BaseTest;

public class TC02_LoginTestCases extends BaseTest
{
	@Test(groups= {"Sanity","Regression","Master"})
	public void Login() throws IOException
	{
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterEmail(p.getProperty("email"));
		loginpage.enterPassword(p.getProperty("password"));
		loginpage.clickLogin();
		loginpage.clickSingnOut();
	}
	
}
