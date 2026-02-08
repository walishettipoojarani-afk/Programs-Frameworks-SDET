package DropDowns;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class StaticDropDown 
{

	public static void main(String[] args) 
	{	
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
	//below is the Direct click is not recommended
		//driver.findElement(By.xpath("//select/option[@value='AED']")).click();
		WebElement dropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select staticDD = new Select(dropdown);
		staticDD.selectByValue("USD");
		System.out.println(staticDD.getFirstSelectedOption().getText());
		staticDD.selectByIndex(2);
		System.out.println(staticDD.getFirstSelectedOption().getText());
		staticDD.selectByVisibleText("INR");
		System.out.println(staticDD.getFirstSelectedOption().getText());
		
	//Static class hold so many options, using for loop im extracting all/1 options
		List<WebElement> option = staticDD.getOptions();
	//normal for loop has indexing
		for(int i=0;i<option.size();i++)
		{
			String Text = option.get(i).getText(); 
			System.out.println("From normal for loop: " + Text);
		}
		
	//enhanced for loop doesnt have indexing format
		for(WebElement opt : option)
		{
			System.out.println("From enhanced for loop: " + opt.getText());
		}
	}

}
