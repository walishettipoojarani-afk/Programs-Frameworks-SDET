package CalanderUI;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		driver.switchTo().frame(0);
	//Method1 : using sendKeys()	
	//	driver.findElement(By.id("datepicker")).sendKeys("12/21/2025"); //date in mm/dd//yyyy format
	//Method2 : using Date picker
		//Expected data
		String date = "21";
		String month = "August";
		String year = "2024";
	//handling future date, month and year 
		driver.findElement(By.id("datepicker")).click(); //opens date picker
		while(true)
		{
			String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			if(currentMonth.equals(month) && currentYear.equals(year))
			{
				break;
			}
			//driver.findElement(By.className("ui-datepicker-next")).click(); //future year and month
			driver.findElement(By.className("ui-datepicker-prev")).click(); //previous year and month
		}
		List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		for(WebElement dates : allDates)
		{
			if(dates.getText().equals(date))
			{
				dates.click();
				break;
			}
		}
	}

}
