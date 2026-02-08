package CheckBoxChecking;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class CheckBox 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.id("ctl00_mainContent_chk_friendsandfamily")).click();
	//Below is to check whether the checkbox was selected or not
		boolean bool = driver.findElement(By.id("ctl00_mainContent_chk_friendsandfamily")).isSelected();
		System.out.println(bool);
		Assert.assertEquals(true, bool);
		driver.findElement(By.xpath("(//input[@type='checkbox'])[3]")).click();
	//below is to get the count of checkboxes available in page
		int size = driver.findElements(By.xpath("(//input[@type='checkbox'])")).size();
		System.out.println(size);
		for(int i=0;i<5;i++)
		{
			String str = driver.findElements(By.xpath("//div[@id='discount-checkbox']/div")).get(i).getText();
			System.out.println(str);
		}
	}
}
