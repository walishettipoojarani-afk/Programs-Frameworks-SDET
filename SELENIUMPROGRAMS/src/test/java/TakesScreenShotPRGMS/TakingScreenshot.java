package TakesScreenShotPRGMS;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class TakingScreenshot 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		TakesScreenshot ts = (TakesScreenshot)driver;
	//Taking screenshot of a full page	
		File sourceFile = ts.getScreenshotAs(OutputType.FILE);
		File targetFile = new File(System.getProperty("user.dir")+"\\Screenshots\\fullScreen.png");
	//copying sourceFile to targetFile using renameTo method	
		sourceFile.renameTo(targetFile);
		
	//Taking screenshot of a particular webElement
		WebElement specificWebEle = driver.findElement(By.xpath("//div[@class='right-align']//fieldset[2]"));
		File partSourceFile = specificWebEle.getScreenshotAs(OutputType.FILE);
		File partTargetFile = new File(System.getProperty("user.dir")+"\\Screenshots\\particularWE.png");
		partSourceFile.renameTo(partTargetFile);
		
	//Taking screenshot of a logo
		WebElement logo = driver.findElement(By.className("logoClass"));
		File sourcelogoFile = logo.getScreenshotAs(OutputType.FILE);
		File targetlogoFile = new File(System.getProperty("user.dir")+"\\Screenshots\\logo.png");
		sourcelogoFile.renameTo(targetlogoFile);
	}

}
