package CalanderUI;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerSDET
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://mui.com/x/react-date-pickers/date-picker/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("(//div[@class='MuiStack-root css-1ry08aw'] //button)[1]")).click();
		driver.findElement(By.xpath("(//div[@role='presentation']//button)[1]")).click();
		List<WebElement> allYears = driver.findElements(By.xpath("//div[@class='MuiYearCalendar-root css-1cky2ox']//button"));
		for(WebElement years : allYears)
		{
			if(years.getText().equals("2026"))
			{
				years.click();
				String selectMonth = driver.findElement(By.xpath("//div[@id='_r_a2_-grid-label']")).getText();
				while(true)
				{
					if(selectMonth.contains("July"))
					{
						driver.findElement(By.xpath("(//div[@class='MuiPickersArrowSwitcher-root css-gvoll6']//button[1])[1]")).click();
					}
				}
			}
		}
		List<WebElement> allDates = driver.findElements(By.xpath("//div[@role='rowgroup']//div//button"));
		for(WebElement dates : allDates)
		{
			if(dates.getText().equals("21"))
			{
				dates.click();
			}	
		}	
	}

}
