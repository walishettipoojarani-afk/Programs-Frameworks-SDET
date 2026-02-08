package WithoutUsingPageFactory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTestCases 
{
	WebDriver driver;
	
	@BeforeClass
	public void setupBrowser()
	{
		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}
	
	@Test
	public void loginTestCase()
	{
		LoginPageObject page = new LoginPageObject(driver);
		page.setUsername("rahulshetty");
		page.setPassword("rahulshettyacademy");
		page.clickCheckbox1();
		page.clickCheckbox2();
		page.clickSignInButton();
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.close();
	}
}
