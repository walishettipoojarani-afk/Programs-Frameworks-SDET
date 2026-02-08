package theDotImplementation;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Apps
{

	public static void main(String[] args)
	{
		WebDriver driver = new EdgeDriver();
		driver.get("https://thedot.wipro.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Apps']")));
		driver.findElement(By.xpath("//a[text()='Apps']")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.id("searchCenterSearchBox")));
		driver.findElement(By.id("searchCenterSearchBox")).sendKeys("MyTime");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@class='modern-search-center__list__item--ufs__link'])[1]")));
		driver.findElement(By.xpath("(//a[@class='modern-search-center__list__item--ufs__link'])[1]")).click();
		Set<String> mywindows = driver.getWindowHandles();
		Iterator<String> it = mywindows.iterator();
		String ParentID = it.next();
		String ChildID = it.next();
		driver.switchTo().window(ChildID);
		driver.findElement(By.className("fill_timesheetbtn")).click();
		driver.findElement(By.className("icon-copy")).click();
		List<WebElement> checkBoxes = driver.findElements(By.className("mdc-checkbox"));
		for(int i=0;i<checkBoxes.size();i++)
		{
			checkBoxes.get(i).click();
		}
		driver.findElement(By.cssSelector("button[aria-label='submit']")).click();
		driver.switchTo().alert().accept();
		driver.findElement(By.className("greenbutton")).click();
		driver.close();
		driver.close();		
	}

}
