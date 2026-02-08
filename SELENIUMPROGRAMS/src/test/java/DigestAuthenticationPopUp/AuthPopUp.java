package DigestAuthenticationPopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthPopUp 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
	//	driver.get("https://the-internet.herokuapp.com/");
	//	driver.findElement(By.linkText("Digest Authentication")).click();
		
		driver.get("https://admin:admin@the-internet.herokuapp.com/digest_auth");
		
		
		  // after clicking to the above link we get Authentication Popup in such
//		  scenario we cant access them via webEle and windohandles // solution is to
//		  send username and passwod in url itself // SYNTAX -->
		
//		  driver.get("https://username:password@the-internet.herokuapp.com/digest_auth");
		 		
	}

}
