package Selenium.PageObjectMedelPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MainMethod
{
	static WebDriver driver = new ChromeDriver();
	public static void main(String[] args) throws InterruptedException
	{
		ForgotPasswordPage login = new ForgotPasswordPage(driver);
		login.SignIn();
		login.ForgotPassword();
		login.Password();
		login.SignIn();
		login.LoginValidation();
		login.tearDown();
	}

}
