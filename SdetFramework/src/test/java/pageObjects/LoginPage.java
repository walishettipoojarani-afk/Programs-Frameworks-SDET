package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage
{
	//Constructor
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locators
	@FindBy(id="userEmail") WebElement email_Text;
	@FindBy(id="userPassword") WebElement pass_Text;
	@FindBy(id="login") WebElement login_btn;
	@FindBy(className="fa-sign-out") WebElement signout_btn;
	
	
	//Actions on Locators
	public void clearEmail()
	{
		email_Text.clear();
	}
	public void clearPass()
	{
		pass_Text.clear();
	}
	public void enterEmail(String email)
	{
		email_Text.sendKeys(email);
	}
	public void enterPassword(String pwd)
	{
		pass_Text.sendKeys(pwd);
	}
	public void clickLogin()
	{
		login_btn.click();
	}
	public void clickSingnOut()
	{
		signout_btn.click();
	}
}
