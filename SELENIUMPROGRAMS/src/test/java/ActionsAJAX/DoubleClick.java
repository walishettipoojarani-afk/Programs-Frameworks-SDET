package ActionsAJAX;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DoubleClick 
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.switchTo().frame(0);
		WebElement field1 = driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement field2 = driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement button = driver.findElement(By.xpath("//body//button"));
		
		field1.clear(); //field1 has by default values so using clear() method to clear the field
		field1.sendKeys("JhansiRaniLaxmiBai");
		
		Actions a = new Actions(driver);
		a.doubleClick(button).perform();
	//	String text = field2.getText(); 
	//getText() doesnt work as getText() will capture only inner text and field2 gets value from field1 so field2 has no inner text
	//in such scenario use getDomAttribute()
		String text = field2.getAttribute("value"); 
		System.out.println(text);
		if(text.equals("JhansiRaniLaxmiBai"))
		{
			System.out.println("Both Fields are matching");
		}
		else
		{
			System.out.println("Both Fields are not matching");
		}
	}

}
