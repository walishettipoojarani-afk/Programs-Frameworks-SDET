package DropDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PassangerCountDropDown 
{

	public static void main(String[] args) throws InterruptedException 
	{
		int n=1;
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		WebElement passDD = driver.findElement(By.id("divpaxinfo"));
		passDD.click();
		Thread.sleep(4000);
	//while loop to click 4 times
	/*	while(n<4)
		{
			driver.findElement(By.id("hrefIncAdt")).click();
			n++;
		} */
	//for loop to click 4 times
		for(int i=1;i<4;i++)
		{
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		driver.findElement(By.id("btnclosepaxoption")).click();
		System.out.println(passDD.getText());
		
	}
}
