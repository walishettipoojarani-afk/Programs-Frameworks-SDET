package DataProviderTestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class BrowserParameterInXML 
{
	WebDriver driver;
	
	@BeforeClass
	@Parameters({"browser"})
	void loginToWeb(String br)
	{
		switch(br)
		{
			case "chrome" : driver = new ChromeDriver();break;
			case "edge" : driver = new EdgeDriver();break;
			case "firefox" : driver = new FirefoxDriver();break;
			default : System.out.println("Invalid browser....");return;
		}
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
	}
	
	@Test
	void typeName()
	{
		driver.findElement(By.id("name")).sendKeys("qwertyuiop");
		WebElement checkbox = driver.findElement(By.id("checkBoxOption2"));
		checkbox.click();
		boolean box = checkbox.isSelected();
		Assert.assertEquals(box, true);
	}
	
	@AfterClass
	void tearDown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.close();
	}
}
