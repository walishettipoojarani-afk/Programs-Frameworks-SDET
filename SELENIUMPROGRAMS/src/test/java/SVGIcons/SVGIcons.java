package SVGIcons;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SVGIcons
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://iconscout.com/icons/testing-ui");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("(//div[@class='container_oSUnQ smallGridIcon_HscH4']//a)[1]")).click();
		
	}

}
