package WebTables;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableVeggiePriceStream 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//span[@class='sort-icon sort-descending']")).click();
		List<String> veggiesPrice;
		do
		{
			List<WebElement> veggiesList = driver.findElements(By.xpath("//tr//td[1]"));
			veggiesPrice = veggiesList.stream().filter(f->f.getText().contains("Rice"))
									.map(m->getPrices(m)).collect(Collectors.toList());
			veggiesPrice.forEach(a->System.out.println("Rice Price from the Table: " + a));
			if(veggiesPrice.size()<1)
			{
				driver.findElement(By.cssSelector("[aria-label='Next']")).click();
			}
		}while(veggiesPrice.size()<1);
		
	}

	private static String getPrices(WebElement m) 
	{
		String prices = m.findElement(By.xpath("following-sibling::td[1]")).getText();
		return prices;
	}

}
