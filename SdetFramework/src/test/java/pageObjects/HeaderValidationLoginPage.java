package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HeaderValidationLoginPage extends BasePage
{
	
	//constructor
	public HeaderValidationLoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	//locator
	@FindBy(xpath="//h3") WebElement header;
	@FindBy(className="fa-sign-out") WebElement logout_btn;
	
	//Action on locator
	public boolean verifyHeader()
	{
		if(header.isDisplayed())
			return true;
		else
			return false;
	}
	public void clickLogout()
	{
		logout_btn.click();
	}
}
