package Introduction;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Introduction
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.close();//only that current window will be closed
		driver.quit();//all associated windows opened by selenium automation will be closed 
		//driver.manage().deleteAllCookies();//all cookies from the chrome window will be deleted
	}

}
