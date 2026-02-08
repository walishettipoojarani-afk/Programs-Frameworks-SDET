package DataProviderTestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderEXMPL
{
	WebDriver driver;
	
	@BeforeClass
	void getURL()
	{
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	@Test(dataProvider="DP")
	void subscribe(String email, String pwd)
	{
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.id("input-email")).sendKeys(email);
		driver.findElement(By.id("input-password")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
	}
	
	@AfterClass
	void tearDown()
	{
		driver.close();
	}
	
	@DataProvider(name="DP",indices= {3}) //indices will choose which data to be sent (index of the data)
	Object[][] loginData()
	{
			Object data[][] = { {"susha@gmail.com","sush@123"},
								{"musha@gmail.com","mush@123"},
								{"Husha@gmail.com","hush@432"},
								{"nia@gmail.com","nia@098"},		
							  };	
			return data;
	}
}
