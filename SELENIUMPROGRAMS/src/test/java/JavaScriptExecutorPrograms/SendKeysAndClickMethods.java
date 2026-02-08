package JavaScriptExecutorPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysAndClickMethods 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		WebElement input = driver.findElement(By.id("autocomplete"));
		WebElement checkbox = driver.findElement(By.id("checkBoxOption1"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
	//below im sending text into input box	
		js.executeScript("arguments[0].setAttribute('value','qwertyuiop')", input);
	
	//below im clicking on a checkbox
		js.executeScript("arguments[0].click()", checkbox);
	}

}
