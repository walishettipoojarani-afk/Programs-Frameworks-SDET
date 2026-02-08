package DropDowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestDropDownPractice 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		String countryText = "uni";
		String expCountry = "United States";
		driver.findElement(By.id("autocomplete")).sendKeys(countryText);
		List<WebElement> countryList = driver.findElements(By.xpath("//ul[@id='ui-id-1']//li"));
		for(WebElement countries : countryList)
		{
			String country = countries.getText();
			if(country.contains(expCountry))
			{
				countries.click();
			}
		}
	}

}
