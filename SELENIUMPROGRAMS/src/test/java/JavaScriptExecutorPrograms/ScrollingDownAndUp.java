package JavaScriptExecutorPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingDownAndUp 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
		driver.manage().window().maximize();
	//scrolling with the help of pixel values	
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)","");
	//JavaScript property that returns the number of pixels the document has been scrolled vertically
		System.out.print("After Scroll to the pixel point: ");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		//System.out.println(js.executeScript("return window.scrollY;"));
	//scrolling with the help of element location
		WebElement flag = driver.findElement(By.xpath("//td//img[@alt='Flag of Qatar']"));
		js.executeScript("arguments[0].scrollIntoView();", flag);
		System.out.print("After Scroll to the specific webelement: ");
		System.out.println(js.executeScript("return window.scrollY;"));
	//scrolling to the end of the page
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.print("After Scroll to the end of the Page: ");
		System.out.println(js.executeScript("return window.scrollY;"));
	//scrolling to the starting point of the page
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		System.out.print("After Scroll to the initial starting point of the Page: ");
		System.out.println(js.executeScript("return window.scrollY;"));
	}

}
