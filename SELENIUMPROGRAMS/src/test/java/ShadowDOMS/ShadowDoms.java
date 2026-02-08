package ShadowDOMS;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDoms 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://dev.automationtesting.in/shadow-dom");
		driver.manage().window().maximize();
		SearchContext mainShadowRoot = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
		WebElement mainShadowEle = mainShadowRoot.findElement(By.cssSelector("#shadow-element"));
		String mainShadowText = mainShadowEle.getText();
		System.out.println(mainShadowText);
		
		SearchContext innerShadowRoot = mainShadowRoot.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
		WebElement innerShadowEle = innerShadowRoot.findElement(By.cssSelector("#nested-shadow-element"));
		String innerShadowText = innerShadowEle.getText();
		System.out.println(innerShadowText);
		
		SearchContext nestedShadowRoot = innerShadowRoot.findElement(By.cssSelector("#nested-shadow-dom")).getShadowRoot();
		WebElement nestedShadowEle = nestedShadowRoot.findElement(By.cssSelector("#multi-nested-shadow-element"));
		String nestedShadowText = nestedShadowEle.getText();
		System.out.println(nestedShadowText);
	}

}
