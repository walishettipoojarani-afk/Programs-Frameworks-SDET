package Assignment;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaginationAssignment 
{
	public static void main(String[] args) throws Exception 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://practice.expandtesting.com/dynamic-pagination-table");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement entryNo = driver.findElement(By.name("example_length"));
		js.executeScript("arguments[0].scrollIntoView()",entryNo);
		
		Select num = new Select(entryNo); 
		List<WebElement> options = num.getOptions();
		num.selectByVisibleText("5");
		String value = entryNo.getAttribute("value");
		int val = Integer.parseInt(value);
		
		List<WebElement> pages = driver.findElements(By.xpath("//div[@id='example_paginate']//ul//li"));
		System.out.println("Number of Pages present: " + pages.size());
		for(int p=1;p<=pages.size()-2;p++)
		{
			if(p>1)
			{
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[@class='pagination']//li//a")));
				driver.findElement(By.xpath("//ul[@class='pagination']//*[normalize-space(text())='"+p+"']")).click();
			}
			List<WebElement> rows = driver.findElements(By.xpath("//table[@id='example']//tbody//tr"));
			System.out.println("Number of Rows present: " + rows.size());
			for(int r=1;r<=val;r++)
			{
				String row = driver.findElement(By.xpath("//table[@id='example']//tbody//tr["+r+"]")).getText();
				System.out.println(row);
			}
		}	
		System.out.println("Completed");
	}
		
}
