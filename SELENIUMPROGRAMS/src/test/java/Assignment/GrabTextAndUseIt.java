package Assignment;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class GrabTextAndUseIt 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		List<WebElement> checkBoxes = driver.findElements(By.xpath("//div[@id='checkbox-example']//label"));
		String selectedOpt = "";
		for(int ind=0;ind<checkBoxes.size();ind++)
		{
			WebElement options = checkBoxes.get(ind);
			String optionText = options.getText();
			System.out.println(optionText);
			if(optionText.contains("2"))
			{
				options.findElement(By.xpath(".//input")).click();
				selectedOpt = options.getText();
				System.out.println("Selected checkbox option: " + selectedOpt);
				break;
			}
		}
		WebElement dropDown = driver.findElement(By.id("dropdown-class-example"));
		Select selectOp = new Select(dropDown);
		selectOp.selectByVisibleText(selectedOpt);
		driver.findElement(By.id("name")).sendKeys(selectedOpt);
		driver.findElement(By.id("alertbtn")).click();
		Alert alertEle = driver.switchTo().alert();
		String alertText = alertEle.getText();
		if(alertText.contains(selectedOpt))
		{
			System.out.println("Your selected option is printing in Alert : " + selectedOpt);
			alertEle.accept();
		}
		else
		{
			System.out.println("Your selected option is not correct in Alert");
		}	
	}

}
