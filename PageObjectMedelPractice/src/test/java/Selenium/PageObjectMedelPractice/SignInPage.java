package Selenium.PageObjectMedelPractice;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class SignInPage extends Property
{
	
	public SignInPage(WebDriver driver)
	{
		super(driver);
		Property ab = new Property(driver);
		ab.NamePassPhoneEmail();
	}

	public void SignIn() throws InterruptedException
	{
		//SignInPage sign = new SignInPage(driver);
		driver.findElement(By.id("inputUsername")).sendKeys(Name);
		driver.findElement(By.name("inputPassword")).sendKeys(Pass);
		Thread.sleep(2000);
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.className("signInBtn")).click();
		//sign.Error();
	}
	private void Error()
	{
		String error = driver.findElement(By.cssSelector("p[class='error']")).getText();
		Assert.assertTrue(true);
		System.out.println(error);
	}
}
