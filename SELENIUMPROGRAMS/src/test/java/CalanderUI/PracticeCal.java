package CalanderUI;

import java.time.Month;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeCal 
{
	static Month convertedMonth(String month)
	{
		HashMap<String,Month> monthMap = new HashMap<String,Month>();
		monthMap.put("Janauary", Month.JANUARY);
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
		Month expMonth = monthMap.get(month);
		if(expMonth == null)
			System.out.println("invalid month......");
		return expMonth;
	}
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		String expectedDate = "26";
		String expectedMonth = "November";
		driver.findElement(By.xpath("//button[@class='react-date-picker__calendar-button react-date-picker__button']")).click();
		for(int i=0;i<5;i++)
		{
			driver.findElement(By.xpath("//button[@class='react-calendar__navigation__arrow react-calendar__navigation__prev-button']")).click();
		}
		while(true)
		{
			String displayedMonth = driver.findElement(By.xpath("//button[@class='react-calendar__navigation__label']")).getText();
			String dispMonth = displayedMonth.split(" ")[0].trim();
			Month expMonth = convertedMonth(expectedMonth);
			Month curMonth = convertedMonth(dispMonth);
			int result = expMonth.compareTo(curMonth);
			if(result > 0)
			{
				//future month
				driver.findElement(By.xpath("//button[@class='react-calendar__navigation__arrow react-calendar__navigation__next-button']")).click();
			}
			else if(result < 0)
			{
				//past month
				driver.findElement(By.xpath("//button[@class='react-calendar__navigation__arrow react-calendar__navigation__prev-button']")).click();
			}
			else
				break;
		}
		List<WebElement> dates = driver.findElements(By.xpath("//div[@class='react-calendar__month-view__days']//button"));
		for(WebElement dt : dates)
		{
			if(dt.getText().equals(expectedDate))
			{
				dt.click();
				break;
			}
		}
	}
}

