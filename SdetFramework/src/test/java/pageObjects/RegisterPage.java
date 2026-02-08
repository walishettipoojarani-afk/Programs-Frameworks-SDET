package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage
{
	//Constructor
	public RegisterPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locators
	@FindBy(className="btn1") WebElement Register_Locator_Btn;
	
	//Actions on Locators Methods
	public void clickRegister()
	{
		Register_Locator_Btn.click();
	}
}
