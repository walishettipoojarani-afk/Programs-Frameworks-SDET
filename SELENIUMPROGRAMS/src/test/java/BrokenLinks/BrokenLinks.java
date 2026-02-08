package BrokenLinks;


import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks 
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("No of links : " + links.size());
		int NoOfBrokenLinks=0;
		for(WebElement linkElem : links)
		{
			String hrefAttVal = linkElem.getAttribute("href");
			if(hrefAttVal == null || hrefAttVal.isEmpty())
			{
				System.out.println("href value is null or it is empty");
				continue;
			}
			else
			{
				try {
			//converted href value from String to URL format	
				URL urlLink = new URL(hrefAttVal);
			//opens connection to the server	
				HttpURLConnection url = (HttpURLConnection)urlLink.openConnection();
			//connect to the server and send URL to the server	
				url.connect();
				int code = url.getResponseCode();
				if(code>=400)
				{
					System.out.println(hrefAttVal +" Its a Broken Link");
					NoOfBrokenLinks++;
				}
				else
				{
					System.out.println(hrefAttVal +" Its not a Broken Link");
				}	
				}
				catch(Exception e)
				{}
			}
		}
		System.out.println("Total no of Broken Links: " + NoOfBrokenLinks);
	}

	
}
