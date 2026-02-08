package UsingPageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPageObject 
{
	WebDriver driver;
	
	//Constructor
	public LoginPageObject(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//Locators
	//there is 1 more way to write locators
//	@FindBy(how=How.ID,using="inputUsername")WebElement usernameText;
	
	//normally we use this...
	@FindBy(id="inputUsername") WebElement usernameText;
	@FindBy(name="inputPassword") WebElement passwordText;
	@FindBy(id="chkboxOne") WebElement checkbox1;
	@FindBy(id="chkboxTwo") WebElement checkbox2;
	@FindBy(className="signInBtn") WebElement signinButton; 
	
	//Action Methods
	public void setUsername(String user)
	{
		usernameText.sendKeys(user);
	}
	public void setPassword(String pwd)
	{
		passwordText.sendKeys(pwd);
	}
	public void clickCheckbox1()
	{
		checkbox1.click();
	}
	public void clickCheckbox2()
	{
		checkbox2.click();
	}
	public void clickSubmit()
	{
		signinButton.click();
	}
}
