package WebTables;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableStream
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
	//below is to get city name which starts with C and the count of cities present in the table	
		List<WebElement> Cities = driver.findElements(By.xpath("//div[@class='tableFixHead']//tbody//td[3]"));
		List<String> city = new ArrayList<>();
		for(WebElement City : Cities)
		{
			String tableText = City.getText();
			city.add(tableText);
			
		}	
		long s = Cities.stream().count();
		System.out.println(s);
		Cities.stream().filter(a->a.getText().startsWith("C")).forEach(c->System.out.println(c.getText()));
		
	
		List<WebElement> priceTable = driver.findElements(By.xpath("//div[@class='tableFixHead']//tbody//td[4]"));
	//addition of prices using stream	
		int sumPrices = priceTable.stream().mapToInt(price->Integer.parseInt(price.getText())).sum();
		System.out.println(sumPrices);
	//below is to sort and get max and min value among the prices	
		List<Integer> prices = new ArrayList<>();
		for(WebElement price : priceTable)
		{
			String text = price.getText();
			int priceInt = Integer.parseInt(text);
			prices.add(priceInt);
		}
		Collections.sort(prices);
		System.out.println("Sorted List: " + prices);
		System.out.println("Maximum price: " + Collections.max(prices));
		System.out.println("Minimum price: " + Collections.min(prices));
	}

}
