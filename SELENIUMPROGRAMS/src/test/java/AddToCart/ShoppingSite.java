package AddToCart;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class ShoppingSite 
{
	WebDriver driver = new ChromeDriver();
	public ShoppingSite()
	{
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().window().maximize();
	}
	public void addToCart()
	{
		String[] veggiesNeeded = {"Mushroom","Mango","Pista","Cucumber","Corn","Walnuts","Raspberry"};
		List<WebElement> veggiesInPage = driver.findElements(By.xpath("//h4[@class='product-name']"));
		for(int i=0;i<veggiesInPage.size();i++)
		{
			String veggies = veggiesInPage.get(i).getText();
			String veggie = veggies.split(" ")[0];
			List<String> neededVeggies = Arrays.asList(veggiesNeeded);
			if(neededVeggies.contains(veggie))
			{
				driver.findElements(By.cssSelector("div[class='products'] button")).get(i).click();
			}
		}
	}
	public void cart()
	{
		driver.findElement(By.cssSelector("a[class='cart-icon']")).click();
		driver.findElement(By.xpath("//div[@class='cart-preview active'] //button")).click();
	}

	public void applyPromoCode()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.cssSelector(".promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector(".promoBtn")).click();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoInfo")));
		String promoText = driver.findElement(By.className("promoInfo")).getText();
		System.out.println(promoText);
		driver.findElement(By.xpath("//button[text()='Place Order']")).click();
	}
	public static void main(String[] args) 
	{
		ShoppingSite shop = new ShoppingSite();
		shop.addToCart();
		shop.cart();
		shop.applyPromoCode();
		
	}

}
