package WithoutUsingPageFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageObject 
{
	WebDriver driver;
	//Constructor
	public LoginPageObject(WebDriver driver)
	{
		this.driver = driver;	
	}
	//locators
	By username_txt_locator = By.id("inputUsername");
	By password_txt_locator = By.name("inputPassword");
	By checkbox1_locator = By.id("chkboxOne");
	By checkbox2_locator = By.id("chkboxTwo");
	By signin_btn_locator = By.className("signInBtn");
	
	//Actions on locators
	public void setUsername(String uname)
	{
		driver.findElement(username_txt_locator).sendKeys(uname);
	}
	
	public void setPassword(String pwd)
	{
		driver.findElement(password_txt_locator).sendKeys(pwd);
	}
	
	public void clickCheckbox1()
	{
		driver.findElement(checkbox1_locator).click();
	}
	
	public void clickCheckbox2()
	{
		driver.findElement(checkbox2_locator).click();
	}
	
	public void clickSignInButton()
	{
		driver.findElement(signin_btn_locator).click();
	}
}
