package Selenium.PageObjectMedelPractice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class Property extends MainMethod
{
	static String Name;
	static String Pass;
	static String Phone;
	static String Email;
	public Property(WebDriver driver) //constructor
	{
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	public void NamePassPhoneEmail()
	{
		Name = "ANAMIKA";
		Pass = "Ana@123";
		Phone = "9123456780";
		Email = "Ana@gmail.com";
	}
	public void tearDown()
	{
		driver.quit();
	}
}
