package ActionsAJAX;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class KeyboardActionOpenWindow
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement link = driver.findElement(By.className("blinkingText"));
		Actions a = new Actions(driver);
		a.keyDown(Keys.CONTROL).click(link).keyUp(Keys.CONTROL).perform();
	//driver.getWindowHandles() this will give me Set<String>
	//i am sending this into List and ArrayList as a parameter to iterate through windows 	
		List<String> ids = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(ids.get(1));
		System.out.println(driver.getTitle());
	}

}
