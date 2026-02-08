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

public class practicePaginationAssignment 
{

	public static void main(String[] args) throws Exception  
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://practice.expandtesting.com/dynamic-pagination-table");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)","");
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		WebElement entryNo = driver.findElement(By.name("example_length"));
		
		Select num = new Select(entryNo); 
		List<WebElement> options = num.getOptions();
		num.selectByVisibleText("3");
		
		List<WebElement> pages = driver.findElements(By.xpath("//div[@id='example_paginate']//ul//li"));
		System.out.println(pages.size());
		for(int p=1;p<=pages.size()-2;p++)
		{
			if(p>1)
			{
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[@class='pagination']//li")));
				driver.findElement(By.xpath("//ul[@class='pagination']//*[normalize-space(text())='"+p+"']")).click();
			}
			List<WebElement> rows = driver.findElements(By.xpath("//table[@id='example']//tbody//tr"));
			System.out.println(rows.size());
			for(int r=1;r<=rows.size();r++)
			{
				String row = driver.findElement(By.xpath("//table[@id='example']//tbody//tr["+r+"]")).getText();
				System.out.println(row);
			}	
		}
		System.out.println("Completed");
	}	
}
