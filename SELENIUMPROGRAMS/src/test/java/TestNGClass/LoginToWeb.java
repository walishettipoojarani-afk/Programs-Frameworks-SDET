package TestNGClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginToWeb 
{
		WebDriver driver = new ChromeDriver();
  
		@Test(priority=0)
		public void getURL() 
		{
	  
			driver.get("https://rahulshettyacademy.com/AutomationPractice/");
			driver.manage().window().maximize();
		}
  
		@Test(priority=1)
		public void checkBox()
		{
			driver.findElement(By.id("checkBoxOption2")).click();;
		}
  
//when priority values are same it will execute alphabetical order
  
		@Test(priority=1)
		public void radioBox()
		{
			driver.findElement(By.cssSelector("input[value='radio2']")).click();;
		}
 
		@Test(priority=2)
		public void inputBox()
		{
			driver.findElement(By.name("enter-name")).sendKeys("Annapoorneshwari");
		}
}
