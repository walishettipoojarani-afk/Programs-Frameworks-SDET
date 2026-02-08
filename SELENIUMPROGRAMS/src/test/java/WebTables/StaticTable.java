package WebTables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable
{

	public static void main(String[] args) 
	{
		int Total=0;
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	//Rows in the Table	
		List<WebElement> products = driver.findElements(By.xpath("//table[@class='table-display']//tr"));
		int rowsNo = products.size();
		System.out.println("Rows present in the table: " +rowsNo);
	//Columns in the Table
		List<WebElement> columns = driver.findElements(By.xpath("//table[@class='table-display']//tr//th"));
		int columnNo = columns.size();
		System.out.println("Columns present in the Table: " +columnNo);
	//below getting all the values from price list and calculating total amount	
		List<WebElement> prices = driver.findElements(By.xpath("//table[@class='table-display']//tr//td[3]"));
		for(int i=0;i<prices.size();i++)
		{
			String price = prices.get(i).getText();
			System.out.println("Before calculation: " + price);
			Total= Total + Integer.parseInt(price);
		}
		System.out.println("After calculation: " + Total);
	//traverse through list for particular row and column i mean data
		for(int r=2;r<=rowsNo;r++)
		{
			for(int c=2;c<columnNo;c++)
			{
				String Course = driver.findElement(By.xpath("//table[@class='table-display']//tr["+r+"]//td["+c+"]")).getText();
				System.out.println("Courses available in Table: "+Course);
			}
		} 
System.out.println("***************************************************************************************************************");
	//Writing for loop to get selenium courses and prices from the table
		for(int row=2;row<=rowsNo;row++)
		{
				String Courses = driver.findElement(By.xpath("//table[@class='table-display']//tr["+row+"]//td[2]")).getText();
				if(Courses.contains("Selenium"))
				{
					String Price = driver.findElement(By.xpath("//table[@class='table-display']//tr["+row+"]//td[3]")).getText();
					System.out.println("Course : " + Courses +"\t Price : " + Price);
				}
		}

	}
}