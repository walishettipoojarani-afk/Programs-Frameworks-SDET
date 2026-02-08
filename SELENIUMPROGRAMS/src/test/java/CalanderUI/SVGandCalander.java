package CalanderUI;

import java.time.Month;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SVGandCalander
{
	static Month ConvertedMonth(String month)
	{
		HashMap<String,Month> monthMap = new HashMap<String,Month>();
		monthMap.put("January", Month.JANUARY);
		monthMap.put("February", Month.FEBRUARY);
		monthMap.put("March", Month.MARCH);
		monthMap.put("April", Month.APRIL);
		monthMap.put("May", Month.MAY);
		monthMap.put("June", Month.JUNE);
		monthMap.put("July", Month.JULY);
		monthMap.put("August", Month.AUGUST);
		monthMap.put("September", Month.SEPTEMBER);
		monthMap.put("October", Month.OCTOBER);
		monthMap.put("November", Month.NOVEMBER);
		monthMap.put("December", Month.DECEMBER);
		Month actMonth = monthMap.get(month);
		if(actMonth == null)
			System.out.println("Invalid Month......");
		return actMonth;
	}
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		String date = "29";
		String month = "March";
		String year = "2020";
		String CurrentYear = "2025";
		
	/*	driver.findElement(By.xpath("(//button[@type='button']//*[name()='svg'])[1]")).click();
		List<WebElement> MMDDYYYY = driver.findElements(By.xpath("//div[@class='react-date-picker__inputGroup']//input[@type='number']"));
		for(WebElement mmddyyyy : MMDDYYYY)
		{
			mmddyyyy.sendKeys(month+date+year);
			break;
		} */
		driver.findElement(By.xpath("//button[@class='react-date-picker__calendar-button react-date-picker__button']")).click();
		//driver.findElement(By.xpath("//button[@class='react-calendar__navigation__label']")).click();
		
		while(true)
		{
			String dispMonth = driver.findElement(By.xpath("//button[@class='react-calendar__navigation__label']//span")).getText();
			String displayMonth = dispMonth.split(" ")[0].trim();
			Month expectedMonth = ConvertedMonth(month);
			Month currentMonth = ConvertedMonth(displayMonth);
			int result = expectedMonth.compareTo(currentMonth);
			if(result > 0)
			{
				//future Month
				driver.findElement(By.cssSelector(".react-calendar__navigation__arrow.react-calendar__navigation__next-button")).click();
			}
			else if(result < 0)
			{
				//past month
				driver.findElement(By.cssSelector(".react-calendar__navigation__arrow.react-calendar__navigation__prev-button")).click();
			}
			else
			{
				break;
			}
		}
		List<WebElement> dates = driver.findElements(By.xpath("//div[@class='react-calendar__month-view__days']//button"));
		for(WebElement dt : dates)
		{
			if(dt.getText().equals(date))
			{
				dt.click();
				break;
			}	
		}
		String theDateText = driver.findElement(By.xpath("//div[@class='react-date-picker__inputGroup']")).getText();
		System.out.println(theDateText);
	}
	

}
