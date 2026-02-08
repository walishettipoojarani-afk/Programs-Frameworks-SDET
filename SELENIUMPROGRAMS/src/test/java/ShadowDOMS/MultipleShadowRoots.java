package ShadowDOMS;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleShadowRoots 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://books-pwakit.appspot.com/");
		driver.manage().window().maximize();
		SearchContext root = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
		WebElement element = root.findElement(By.cssSelector("#input"));
		element.sendKeys("qwertyuiop");
		
	}	
}
