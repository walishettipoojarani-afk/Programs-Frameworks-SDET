package Assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FlightAssignment 
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
	//Selecting fromOptions and choosing place with the help of Select Class	
		WebElement fromOptions = driver.findElement(By.name("fromPort"));
		Select from = new Select(fromOptions);
		from.selectByVisibleText("Mexico City");
	//Selecting toOptions and choosing place with the help of Select Class	
		WebElement toOptions = driver.findElement(By.name("toPort"));
		Select to = new Select(toOptions);
		to.selectByVisibleText("Rome");
	//Click on Button	
		driver.findElement(By.className("btn-primary")).click();
	
	//Collect all values from table
		double leastPrice=Double.POSITIVE_INFINITY;
		int CheapestRowCol=0;
	//List index starts from 0	
		List<WebElement> flightPrices = driver.findElements(By.xpath("//table[@class='table']//tbody//tr//td[6]"));
		System.out.println(flightPrices.size());
	//WebElement Table index starts from 1 so given i value as 1	
		for(int i=1;i<flightPrices.size()-1;i++)
			{
				String prices = flightPrices.get(i).getText();
				System.out.println("All Flight Price List : " + prices);
				String ActualPrice = prices.replace("$","").trim();
				double price = Double.parseDouble(ActualPrice);
				if(price<leastPrice)
				{
					leastPrice = price;
					CheapestRowCol = i+1;
				}
			}	
		System.out.println("Cheapest flight Price: " + leastPrice);	
		System.out.println("Cheapest Row Col: " + CheapestRowCol);
		driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+CheapestRowCol+"]//td[1]")).click();
		driver.findElement(By.id("inputName")).sendKeys("AhilyaBai");
		driver.findElement(By.id("address")).sendKeys("NanaWadi");
		driver.findElement(By.id("city")).sendKeys("Mumbai");
		driver.findElement(By.id("state")).sendKeys("Maharashtra");
		driver.findElement(By.id("zipCode")).sendKeys("537890");
		WebElement CardType = driver.findElement(By.id("cardType"));
		Select card = new Select(CardType);
		card.selectByVisibleText("Diner's Club");
		driver.findElement(By.id("creditCardNumber")).sendKeys("786854321367");
		WebElement month = driver.findElement(By.id("creditCardMonth"));
		month.clear();
		month.sendKeys("06");
		WebElement year = driver.findElement(By.id("creditCardYear"));
		year.clear();
		year.sendKeys("2023");
		driver.findElement(By.id("nameOnCard")).sendKeys("AhilyaBaiHolkar");
		driver.findElement(By.id("rememberMe")).click();
		driver.findElement(By.cssSelector(".btn.btn-primary")).click();
		String message = driver.findElement(By.xpath("//div[@class='container hero-unit']//h1")).getText();
		System.out.println(message);
	}

}
