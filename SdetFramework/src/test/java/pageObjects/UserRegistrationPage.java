package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class UserRegistrationPage extends BasePage
{
	//Constructor
	public UserRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locators
	@FindBy(id="firstName") WebElement firstName_locator_text;
	@FindBy(id="lastName") WebElement lastName_locator_text;
	@FindBy(id="userEmail") WebElement email_locator_text;
	@FindBy(id="userMobile") WebElement phoneNum_locator_text;
	@FindBy(className="custom-select") WebElement selectOptions_locator;
	@FindBy(xpath="//input[@value='Male']") WebElement genderMale_locator_radio;
	@FindBy(xpath="//input[@value='Female']") WebElement genderFemale_locator_radio;
	@FindBy(id="userPassword") WebElement password_locator_text;
	@FindBy(id="confirmPassword") WebElement confirmPassword_locator_text;
	@FindBy(xpath="//input[@type='checkbox']") WebElement checkBox_locator;
	@FindBy(name="login") WebElement submit_locator_button;
	@FindBy(className="headcolor") WebElement login_success_txt;
	
	//Actions on Locators
	public void setFirstName(String FName)
	{
		firstName_locator_text.sendKeys(FName);
	}
	public void setLastName(String LName)
	{
		lastName_locator_text.sendKeys(LName);
	}
	public void setEmail(String email)
	{
		email_locator_text.sendKeys(email);
	}
	public void setPhoneNum(String phone)
	{
		phoneNum_locator_text.sendKeys(phone);
	}
	public void selectOptions(String option)
	{
		Select options = new Select(selectOptions_locator);
		options.selectByVisibleText(option);
	}
	public void selectRadioButton(String gender)
	{
		if(gender.equals("Male"))
		{
			genderMale_locator_radio.click();
		}
		else
		{
			genderFemale_locator_radio.click();
		}
	}
	public void setPassword(String pwd)
	{
		password_locator_text.sendKeys(pwd);
		confirmPassword_locator_text.sendKeys(pwd);
	}
	public void termsCheckbox()
	{
		checkBox_locator.click();
	}
	public void submitButton()
	{
		submit_locator_button.click();
	}
	public void getLoginSuccessText()
	{
		System.out.println(login_success_txt.getText());
		Assert.assertEquals(login_success_txt.getText(), "Account Created Successfully");
	}
}
