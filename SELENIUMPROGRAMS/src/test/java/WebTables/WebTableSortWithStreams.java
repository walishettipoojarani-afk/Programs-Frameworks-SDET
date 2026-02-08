package WebTables;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableSortWithStreams 
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		driver.findElement(By.className("sort-icon")).click();
		List<WebElement> veggiesList = driver.findElements(By.xpath("//table[@class='table table-bordered']//td[1]"));
		for(WebElement veggies : veggiesList)
		{
			String veggiesText = veggies.getText();
// For each veggie, filter the entire list to find matching items
// If "Brinjal" matches "Brinjal", print it			
			veggiesList.stream().filter(veg->veg.getText().contentEquals(veggiesText)).forEach(print->System.out.println(print.getText()));
		}	
// Convert to String list and sort - single operation
	    List<String> sortedVeggies = veggiesList.stream().map(WebElement::getText).sorted().collect(Collectors.toList());
	    System.out.println("Easy sorting : " + sortedVeggies);
	    
// Convert WebElements to String list, Extract text from each WebElement and Collect into List<String>
	    List<String> veggieStreamText = veggiesList.stream().map(m->m.getText()).collect(Collectors.toList());
		veggieStreamText.stream().sorted().forEach(p->System.out.println("After sorting: " + p));
	}

}
