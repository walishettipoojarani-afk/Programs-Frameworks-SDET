package AlertHandling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts 
{
	static WebDriver driver = new ChromeDriver();
	private static String Name;
	public Alerts(WebDriver driver)
	{
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
	}
	public void Name()
	{
		Name = "Sharvari";
	}
	public void InputName()
	{
		Alerts a1 = new Alerts(driver);
		a1.Name();
		WebElement EnterName = driver.findElement(By.id("name"));
		EnterName.sendKeys(Name);
	}
	public void AlertAccept()
	{
		driver.switchTo().alert().accept();
	}
	public void ConfirmAccept()
	{
		driver.switchTo().alert().accept();
	}
	public void ConfirmDismiss()
	{
		driver.switchTo().alert().dismiss();
	}
	public void ConfirmClickMethod()
	{
		WebElement Confirm = driver.findElement(By.id("confirmbtn"));
		Confirm.click();
	}
	public void AlertClickMethod()
	{
		WebElement Alert = driver.findElement(By.id("alertbtn"));
		Alert.click();
	}
	public static void main(String[] args) throws InterruptedException 
	{
		Alerts a = new Alerts(driver);
		a.InputName();
		a.AlertClickMethod();
		a.AlertAccept();
		a.ConfirmClickMethod();
		a.ConfirmAccept();
		a.ConfirmClickMethod();
		a.ConfirmDismiss();
	}

}
