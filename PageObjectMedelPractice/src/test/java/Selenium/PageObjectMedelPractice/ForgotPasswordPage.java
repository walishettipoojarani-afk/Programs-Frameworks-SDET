package Selenium.PageObjectMedelPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends SignInPage
{
	public ForgotPasswordPage(WebDriver driver)
	{
		super(driver);
		SignInPage si = new SignInPage(driver);
	}
	public void ForgotPassword()
	{
		driver.findElement(By.cssSelector(".forgot-pwd-container")).click();
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys(Name);
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys(Email);
		driver.findElement(By.xpath("//input[3]")).sendKeys(Phone);
		driver.findElement(By.className("reset-pwd-btn")).click();
	}
	public void Password() throws InterruptedException //capturing password
	{
		Thread.sleep(2000);
		String text = driver.findElement(By.className("infoMsg")).getText();
	//Please use temporary password 'rahulshettyacademy' to Login.
		//String Password = text.split("'")[1].split("'")[0].trim();
		String Password = text.split("'")[1];
		System.out.println(Password);
		Pass = Password;
		driver.findElement(By.className("go-to-login-btn")).click();
	}
	public void LoginValidation()
	{
		String LoginSuccessText = driver.findElement(By.xpath("//div/p")).getText();
		System.out.println(LoginSuccessText);
		driver.findElement(By.className("logout-btn")).click();
	}
}
