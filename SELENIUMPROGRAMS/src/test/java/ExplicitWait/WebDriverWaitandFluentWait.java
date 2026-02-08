package ExplicitWait;

import java.time.Duration;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverWaitandFluentWait 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("");
		driver.get("https://the-internet.herokuapp.com/dynamic_loading");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Example 1: Element on page that is hidden")).click();
		driver.findElement(By.xpath("//div[@id='start']/button")).click();
		
	//first i will apply Explicit WebDriverWait
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[id='finish']")));
		String finishText = driver.findElement(By.cssSelector("div[id='finish']")).getText();
		System.out.println(finishText);
		
	//Now i will apply Explicit FluentWait
		Wait<WebDriver> wait1 = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(3)).ignoring(NoSuchElementException.class);
	/*	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[id='finish']")));
		String finishText = driver.findElement(By.cssSelector("div[id='finish']")).getText();
		System.out.println(finishText); */
		
		WebElement ele = wait1.until(new Function<WebDriver,WebElement>()
				{
					public WebElement apply(WebDriver driver) 
					{
						return driver.findElement(By.cssSelector("div[id='finish']"));
					}
			
				});
		String finishText1 = driver.findElement(By.cssSelector("div[id='finish']")).getText();
		System.out.println(finishText1);
	}

}
