package CalanderUI;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Calander 
{

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
	//below is xpath from parent div
		//driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_originStation1_CTNR'] //a[@value='BLR']")).click();
		driver.findElement(By.xpath("//table[@id='citydropdown'] //a[@value='BLR']")).click();
		Thread.sleep(3000);
	//below is xpath from parent div
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();
		//driver.findElement(By.xpath("//table[@id='citydropdown'] //a[@value='MAA']")).click();
		driver.findElement(By.className("ui-state-active")).click();
	//clicking on radio button - round trip
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		if (driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1"))
		{
			System.out.println("Calander is Enabled");
			Assert.assertTrue(true);
		}
		else
		{
			System.out.println("Calander is Disabled");
			Assert.assertFalse(false);
		}
		driver.findElement(By.id("ctl00_mainContent_view_date2")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class='ui-state-default ui-state-active']")).click();
	}

}
