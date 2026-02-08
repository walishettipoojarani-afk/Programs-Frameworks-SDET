package UsingPageFactory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTestCases 
{
	WebDriver driver;
	
	@BeforeTest
	public void setupDriver()
	{
		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}
	
	@Test
	public void LoginTC()
	{
		LoginPageObject page = new LoginPageObject(driver);
		page.setUsername("rahulshetty");
		page.setPassword("rahulshettyacademy");
		page.clickCheckbox1();
		page.clickCheckbox2();
		page.clickSubmit();
	}
	
	@AfterTest
	public void tearDown()
	{
		driver.close();
	}
}
