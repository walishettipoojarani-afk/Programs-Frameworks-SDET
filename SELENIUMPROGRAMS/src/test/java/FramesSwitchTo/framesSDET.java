package FramesSwitchTo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class framesSDET 
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='frame_1.html']")));
		WebElement inputBox = driver.findElement(By.xpath("//form/div/input[@type='text']"));
		inputBox.sendKeys("abcdefghijklmnopqrstuvwxyz");
		driver.switchTo().defaultContent();
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='frame_2.html']")));
		driver.findElement(By.xpath("//form[@id='id2']//input")).sendKeys("0987654321qwertyuiop");
		driver.switchTo().defaultContent();
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='frame_3.html']")));
		driver.findElement(By.cssSelector("form input[type='text']")).sendKeys("!@#$%^&)(*&");
		driver.switchTo().frame(0);
		WebElement radioButton = driver.findElement(By.xpath("//div[@class='AB7Lab Id5V1']"));
		//radioButton.click();
	//below using JSExecutor to click on the radio button (same as line 31)
	//through javascript executor performing click operation	
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", radioButton);
		driver.switchTo().defaultContent();
	}

}
