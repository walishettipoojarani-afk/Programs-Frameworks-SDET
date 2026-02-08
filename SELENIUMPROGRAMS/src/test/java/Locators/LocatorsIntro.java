package Locators;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LocatorsIntro 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//failed login scenario
		driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("rahul123");
		driver.findElement(By.className("signInBtn")).click();
		System.out.println(driver.findElement(By.cssSelector(".error")).getText());
		driver.findElement(By.linkText("Forgot your password?")).click();
		driver.findElement(By.cssSelector("input[placeholder='Name']")).sendKeys("rahul");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("rahul@gmail.com");
		driver.findElement(By.cssSelector("input[type='text']:nth-child(4)")).sendKeys("9234568765");
		driver.findElement(By.xpath("//div/button[2]")).click();
		String Text = driver.findElement(By.cssSelector("form p")).getText();
		//System.out.println(Text);
		String t = Text.split("'")[1].split("'")[0].trim();
		System.out.println(t);
		driver.findElement(By.className("go-to-login-btn")).click();
//successful login scenario
		driver.findElement(By.id("inputUsername")).sendKeys("contact@rahulshettyacademy.com");
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys(t);
		driver.findElement(By.name("chkboxOne")).click();
		driver.findElement(By.xpath("//input[@value='agreeTerms']")).click();
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
		String exp = driver.findElement(By.xpath("//div[@class='login-container']/p")).getText();
		System.out.println(exp);
		String act = "You are successfully logged in.";
		Assert.assertEquals(act, exp);
		driver.findElement(By.cssSelector("div[class='login-container'] button")).click();
		driver.close();;
	}

}
