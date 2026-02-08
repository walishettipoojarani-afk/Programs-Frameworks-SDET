package WindowHandling;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ChildWindow extends ParentWindow
{
	
	public ChildWindow(WebDriver driver) 
	{
		super(driver);
		
	}
	public String getUserName()
	{
		driver.findElement(By.cssSelector(".blinkingText")).click();
		Set<String> windows = driver.getWindowHandles();
	//1st approach to get window and child IDs to iterate using Iterator Interface
	/*	Iterator<String> it = windows.iterator();
		String Parent = it.next();
		String Child = it.next();
		driver.switchTo().window(Child);
		driver.manage().window().maximize();
		String Username = driver.findElement(By.xpath("//strong/a")).getText();
		driver.switchTo().window(Parent);
		return Username; */
	//2nd approach to get window and child IDs to iterate using List and ArrayList
		List<String> windowIds = new ArrayList(windows);
		String parentId = windowIds.get(0);
		String childId = windowIds.get(1);
		driver.switchTo().window(childId);
		String Username1 = driver.findElement(By.xpath("//strong/a")).getText();
		driver.switchTo().window(parentId);
		return Username1; 
		
		}
	public static void main(String[] args) 
	{
		ChildWindow c = new ChildWindow(driver);
		c.getUserName();
		c.login();
	}

}
