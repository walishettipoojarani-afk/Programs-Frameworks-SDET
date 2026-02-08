package WebTables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PaginationTable 
{

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/dynamic-pagination-table");
		List<WebElement> noOfPages = driver.findElements(By.xpath("//ul[@class='pagination']//li"));
		int pages = noOfPages.size();
		System.out.println("No of Pages: " +pages);
		List<WebElement> noOfRows = driver.findElements(By.xpath("//tbody[@id='demo']//tr"));
		int rows = noOfRows.size();
		System.out.println("No of Rows: " +rows);
		for(int p=1;p<=4;p++)
		{
			if(p>1)
			{
				Thread.sleep(5000);
				WebElement activePage = driver.findElement(By.xpath("//ul[@class='pagination']//*[normalize-space(text())='"+p+"']"));
				activePage.click();
				Thread.sleep(5000);
			}
		for(int r=1;r<=rows;r++)
		{
			String customerName = driver.findElement(By.xpath("//tbody[@id='demo']//tr["+r+"]//td[1]")).getText();
			String state = driver.findElement(By.xpath("//tbody[@id='demo']//tr["+r+"]//td[4]")).getText();
			String sports = driver.findElement(By.xpath("//tbody[@id='demo']//tr["+r+"]//td[6]")).getText();
			System.out.println("CustomerName: "+customerName+"\t"+"State: "+state+"\t"+"Sports/Activities: "+sports);
		}
		}
	}
}
