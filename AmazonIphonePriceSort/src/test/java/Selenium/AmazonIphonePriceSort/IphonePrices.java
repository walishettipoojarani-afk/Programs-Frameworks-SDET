package Selenium.AmazonIphonePriceSort;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IphonePrices 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone");
		driver.findElement(By.id("nav-search-submit-button")).click();
		List<WebElement> allPrice = driver.findElements(By.xpath("//span[@class='a-price-whole']"));
		List<Integer> Price = new ArrayList<>();
		for(WebElement prices : allPrice)
		{
			String priceText = prices.getText().replace(",", "");
			Price.add(Integer.parseInt(priceText));
		}
		Collections.sort(Price);
		System.out.println("Ascending order of the Price List:" + Price);
		System.out.println("Minimum Value:" + Collections.min(Price));
		System.out.println("Maximum Value:" + Collections.max(Price));
		Collections.reverse(Price);
		System.out.println("Descending order of the Price List:" + Price);
	}

}
