package Selenium.AmazonEcart;


import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonCart
{
	public static void main(String[] args) throws Exception 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		String ReqItem = "laptop";
		String ExpBrand = "HP";
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(ReqItem);
		driver.findElement(By.id("nav-search-submit-button")).click();
		List<WebElement> brandFilter = driver.findElements(By.xpath("//div[@id='brandsRefinements']//li//a"));
		for(int ind=0;ind<brandFilter.size();ind++)
		{
			WebElement brands = brandFilter.get(ind);
			wait.until(ExpectedConditions.elementToBeClickable(brands));
			if(brands.getText().contains(ExpBrand))
			{
				brands.click();
				break;
			}
		}
		Thread.sleep(5000);
		List<WebElement> allPrices = driver.findElements(By.xpath("//span[@class='a-price-whole']"));
		List<Integer> sortPrice = new ArrayList<>();
		for(int index=0;index<allPrices.size();index++)
		{
			String priceText = allPrices.get(index).getText();
			String price = priceText.replace(",", "");
			if(price != null)
			{
				System.out.println("all the prices: " + price);	
			}
			sortPrice.add(Integer.parseInt(price));
		}	
		Collections.sort(sortPrice);
		System.out.println("Prices In Ascending Order: " + sortPrice);
		System.out.println("Maximum Price of Laptop in the page: " + Collections.max(sortPrice));
		System.out.println("Minimum Price of Laptop in the page: " + Collections.min(sortPrice));
	}

}
