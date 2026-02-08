package ActionsAJAX;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
		WebElement rightClick = driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		WebElement delete = driver.findElement(By.xpath("//ul[@class='context-menu-list context-menu-root']//li[5]"));
		Actions a = new Actions(driver);
		a.contextClick(rightClick).perform();
		a.moveToElement(delete).click().perform();
		driver.switchTo().alert().accept();
	}

}
