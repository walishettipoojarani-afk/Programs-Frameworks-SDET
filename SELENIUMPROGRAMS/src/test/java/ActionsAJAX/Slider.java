package ActionsAJAX;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/slider/");
		driver.manage().window().maximize();
		driver.switchTo().frame(0);
		WebElement slider = driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default']"));
		System.out.println("Default location of slider: " + slider.getLocation());
		Actions a = new Actions(driver);
		a.dragAndDropBy(slider, 100, 3).perform();
		System.out.println("After increasing location of slider: " + slider.getLocation());
		a.dragAndDropBy(slider, -30, 3).perform();
		System.out.println("After decreasing location of slider: " + slider.getLocation());
	}

}
