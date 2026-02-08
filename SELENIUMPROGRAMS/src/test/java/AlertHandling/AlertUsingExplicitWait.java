package AlertHandling;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class AlertUsingExplicitWait 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("confirmbtn")).click();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		Alert a = wait.until(ExpectedConditions.alertIsPresent());
		String text = a.getText();
		System.out.println(text);
		a.accept();
	}

}
