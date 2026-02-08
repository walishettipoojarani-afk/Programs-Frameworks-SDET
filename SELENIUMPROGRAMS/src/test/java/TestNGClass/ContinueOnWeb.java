package TestNGClass;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class ContinueOnWeb extends LoginToWeb
{
		@Test(priority=3)
		public void clickAlert() 
		{
			driver.findElement(By.id("alertbtn")).click();
		}
}
