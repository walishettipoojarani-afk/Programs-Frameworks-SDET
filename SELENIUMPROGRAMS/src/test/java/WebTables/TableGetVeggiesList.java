package WebTables;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class TableGetVeggiesList 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		driver.findElement(By.id("search-field")).sendKeys("Rice");
		List<WebElement> veggies = driver.findElements(By.xpath("//tr//td[1]"));
		List<WebElement> veggiesList = veggies.stream().filter(veg->veg.getText().contains("Rice")).collect(Collectors.toList());
		Assert.assertEquals(veggies.size(), veggiesList.size());
		System.out.println("Size: " + veggies.size() +"\n"+ "Stream Size: " + veggiesList.size());
	}

}
