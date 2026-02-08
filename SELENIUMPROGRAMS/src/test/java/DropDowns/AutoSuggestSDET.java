package DropDowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestSDET
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("APjFqb")).sendKeys("selenium");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		List<WebElement> list = driver.findElements(By.xpath("//ul[@class='G43f7e']//li//div[@class='lnnVSe']"));
		int size = list.size();
		System.out.println("Length of list: " + size);
	/*	for(int i=0;i<size;i++)
		{
			System.out.println(list.get(i).getText());
			if(list.get(i).getText().equals("selenium"))
			{
				list.get(i).click();
				break;
			}
		} */
		for(WebElement li : list)
		{
			li.getText();
			System.out.println(li.getText());
			if(li.getText().equalsIgnoreCase("selenium"))
			{
				li.click();
			}
		}
	}

}
