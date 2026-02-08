package Selenium.AmazonEcart;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonCartPractice 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		String Search = "laptop";
		String ExpRam = "32 GB";
		WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
		searchBox.sendKeys(Search);
		driver.findElement(By.id("nav-search-submit-button")).click();
//using keys we can press enter 	
	//	String key = Keys.chord(Keys.ENTER);
	//	searchBox.sendKeys(key);
			
		List<WebElement> chooseRam = driver.findElements(By.xpath("//ul[@id='filter-p_n_g-1003119721111']//span//a"));
	//	js.executeScript("window.scrollBy(0,200)", "");
	/*	for(int ram=0;ram<chooseRam.size();ram++)
		{
			System.out.println("**********************************");
			WebElement rams = chooseRam.get(ram);
			wait.until(ExpectedConditions.elementToBeClickable(rams));
			if(rams.getText().contains(ExpRam))
			{
				rams.click();
				break;
			}
		} */
		chooseRam.stream().filter(r->r.getText().contains(ExpRam)).findFirst().get().click();
		
/*		chooseRam.stream().filter(r->r.getText().contains(ExpRam)).findFirst().ifPresent
		(first->
		{
			wait.until(ExpectedConditions.elementToBeClickable(first));
			first.click();
		}); */
	}

}
