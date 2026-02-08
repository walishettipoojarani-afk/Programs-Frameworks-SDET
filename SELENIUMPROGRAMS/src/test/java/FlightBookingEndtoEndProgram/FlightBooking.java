package FlightBookingEndtoEndProgram;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FlightBooking 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
	//click on departure city 	
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
	//selecting departure city and clicking
		driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_originStation1_CTNR'] //a[@value='MAA']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	//selecting arrival city and clicking	
		driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='DEL']")).click();
	//selecting departure date and clicking	
		Thread.sleep(3000);
		driver.findElement(By.cssSelector(".ui-state-active")).click();
	//click on round-trip radio button	
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
	//click on return date
		driver.findElement(By.id("ctl00_mainContent_view_date2")).click();
	//selecting the return date and clicking
		Thread.sleep(5000);
		driver.findElement(By.cssSelector(".ui-state-active")).click();
	//click on passengers
		driver.findElement(By.id("divpaxinfo")).click();
	//click on + to add Adults
		int i;
		for(i=1;i<4;i++)
		{
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		System.out.println("Number of Adults added: " + i);
	//click on + to add children	
		int j;
		for(j=0;j<2;j++)
		{
			driver.findElement(By.id("hrefIncChd")).click();
		}
		System.out.println("Number of Children added: " + j);
	//click on Done button	
		driver.findElement(By.id("btnclosepaxoption")).click();
	//capturing select options in WebElement	
		WebElement currency = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
	//below is select class which we can use to select options 	
		Select option = new Select(currency);
		option.selectByContainsVisibleText("USD");
		option.selectByIndex(2);
	//click on Senior citizen Checkbox
		driver.findElement(By.id("ctl00_mainContent_chk_SeniorCitizenDiscount")).click();
	//click on search button
		driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();
	}

}
