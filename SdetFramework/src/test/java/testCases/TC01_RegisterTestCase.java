package testCases;

import org.testng.annotations.Test;

import pageObjects.RegisterPage;
import pageObjects.UserRegistrationPage;
import testBase.BaseTest;

public class TC01_RegisterTestCase extends BaseTest {
	@Test(groups= {"Sanity","Master"})
	public void registeration() {
		logger.info("*******Starting the Execution*******");
		try {
			String password = randomPass();
			String email = randomString();
			RegisterPage register = new RegisterPage(driver);
			register.clickRegister();
			UserRegistrationPage registration = new UserRegistrationPage(driver);
			logger.info("*******Regestering the form*******");
			registration.setFirstName(randomString());
			registration.setLastName(randomString());
			registration.setEmail( email+"@gmail.com");
			registration.setPhoneNum(randomNum());
			registration.selectOptions("Engineer");
			registration.selectRadioButton("Male");
			registration.setPassword(password);
			registration.termsCheckbox();
			registration.submitButton();
			registration.getLoginSuccessText();
		} 
		catch (Exception e)
		{
			logger.error("error message.....");
			logger.debug("debug logs..");
		}
	}
}
