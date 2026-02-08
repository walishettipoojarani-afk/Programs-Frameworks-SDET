package TestNGListeners;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//@Listeners(TestNGListeners.MyListener.class)
public class TestNGListenersEXMPL 
{
	WebDriver driver;
	
	@BeforeClass
	public void getURL() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	
	@Test(priority=1)
	public void logoCheck()
	{
		boolean logo = driver.findElement(By.className("logoClass")).isDisplayed();
		Assert.assertTrue(logo);
	}
	
	@Test(priority=2)
	public void urlCheck()
	{
		Assert.assertEquals(driver.getCurrentUrl(), "https://rahulshettyacademy.com/");
	}
	
	@Test(priority=3,dependsOnMethods={"urlCheck"})
	public void titleCheck()
	{
		Assert.assertEquals(driver.getTitle(), "Practice Page");
	}
	
	@AfterClass
	public void tearDown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.close();
	} 
}
