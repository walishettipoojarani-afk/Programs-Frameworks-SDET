package ActionsAJAX;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class MouseActions 
{
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://amazon.in");
		driver.manage().window().maximize();
		Actions a = new Actions(driver);
	//build()-->used to compile the actions	and store in Action class later we can perform those actions
	//it will build the actions n keep/store in in Action class so that later we can perform those actions 	
		Action sequesne = a.moveToElement(driver.findElement(By.cssSelector("div[id='nav-link-accountList'] a"))).build();
		sequesne.perform();
	//perform()-->Selenium will call build() internally, perform will perform all actions when its called.
		a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().sendKeys("Monitor").perform();
	}
}
