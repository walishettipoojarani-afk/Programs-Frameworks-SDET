package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ParentChildXPATH 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	//From parent to child and child to sibling traversing using Absolute XPath
		String sib = driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[2]")).getText();
		System.out.println(sib);
	//From parent to child and child to preceding sibling 
	//preceding sibling is -> for example 3 buttons are there 1st button is preceding sibling for 2nd button
		String preSib = driver.findElement(By.xpath("//header/div/button[2]/preceding-sibling::button")).getText();
		System.out.println(preSib);
	}

}
