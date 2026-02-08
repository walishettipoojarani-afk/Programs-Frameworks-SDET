package Assignment;

import java.awt.Window;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CollectLinksFromPage
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
	//Below is to Print all the Links present in the page	
		System.out.println(driver.findElements(By.tagName("a")).size());
	//Now collect links present in the footer
		WebElement footer = driver.findElement(By.xpath("//div[@id='gf-BIG']"));
		List<WebElement> footerLinks = footer.findElements(By.tagName("a"));
	//below xpath also works 	
	//	List<WebElement> footerLinks = footer.findElements(By.xpath(".//li"));
		int linksSize = footerLinks.size();
		System.out.println(linksSize);
	//Parse through all the footer links inside 1 block and click on particular link which matches the
		WebElement Block1 = footer.findElement(By.xpath(".//ul"));
	//when i want to click on particular link then better to go with t   he tagName	
		List<WebElement> linksInBlock1 = Block1.findElements(By.tagName("a"));
		int blockLinkSize = linksInBlock1.size();
		System.out.println(blockLinkSize);
		for(int ind=1;ind<blockLinkSize;ind++)
		{
			WebElement links = linksInBlock1.get(ind);
			System.out.println(links.getText());
			if(links.getText().equalsIgnoreCase("Appium"))
			{
				String keys = Keys.chord(Keys.CONTROL,Keys.ENTER);
				linksInBlock1.get(ind).sendKeys(keys);
				break;
			}
		}
		Set<String> tabs = driver.getWindowHandles();
	//you can iterate through iterator interface
		Iterator<String> it = tabs.iterator();
		String parentWin = it.next();
		String childWin = it.next();
	//you can iterate through list interface	
		List<String> tab = new ArrayList(tabs);
		String parent = tab.get(0);
		String child = tab.get(1);
		
		driver.switchTo().window(child);
		System.out.println(driver.getCurrentUrl());
	}

}
