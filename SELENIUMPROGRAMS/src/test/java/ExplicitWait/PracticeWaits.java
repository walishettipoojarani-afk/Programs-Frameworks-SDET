package ExplicitWait;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeWaits 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com");
		driver.manage().window().maximize();
//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//Explicit WebDriverWait
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@class='gLFyf']")));
//Explicit FluentWait
	//1st Method	
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10))
			.pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);
		WebElement fun = wait.until(new Function<WebDriver,WebElement>()
				{
				public WebElement apply(WebDriver driver)
				{
					return driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
				}
				});
//Explicit FluentWait
	//2nd Method
		Wait<WebDriver> fw = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);
		fw.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@class='gLFyf']")));
	}

}
