package CheckBoxChecking;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class CheckBoxAsmnt 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		WebElement opt = driver.findElement(By.id("checkBoxOption1"));
		opt.click();
		Assert.assertTrue(opt.isSelected());
		opt.click();
		Assert.assertFalse(opt.isSelected());
		int size = driver.findElements(By.cssSelector("input[type='checkbox']")).size();
		System.out.println("How many checkboxes present in the page? : " + size);
	}

}
