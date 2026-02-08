package ReadWriteDataFromExcel;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FDCalculator
{

	public static void main(String[] args) throws IOException, InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.paisabazaar.com/fd-fixed-deposit-calculator/");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));	
		
		String filePath = System.getProperty("user.dir")+"\\TestDataExcels\\FDcalc.xlsx";
		int rows = ExcelUtils.getRowCount(filePath, "Sheet1");
		for(int ind=1;ind<=rows;ind++)
		{
		//collecting webelements
			WebElement PrincipalAmt = driver.findElement(By.id("principal_amount"));
			WebElement RateOfInt = driver.findElement(By.id("rate_of_interest_w"));
			WebElement Tennure = driver.findElement(By.id("tennure"));
			Select Period = new Select(driver.findElement(By.id("tennureType")));
			String Act_MV = driver.findElement(By.id("maturityAmount")).getText().replaceAll(",","").replaceAll("₹", "");
			System.out.println("Actual Amount :" + Act_MV);
		//collecting values from excel file
			String PA = ExcelUtils.getCellData(filePath, "Sheet1", ind, 0);
			String PER1 = ExcelUtils.getCellData(filePath, "Sheet1", ind, 1);
			String PER2 = ExcelUtils.getCellData(filePath, "Sheet1", ind, 2);
			String EXP_MV = ExcelUtils.getCellData(filePath, "Sheet1", ind, 3);
			
			wait.until(ExpectedConditions.elementToBeClickable(PrincipalAmt));
		//clearing the values from webelement	
			PrincipalAmt.clear();
			Tennure.clear();
			
			wait.until(ExpectedConditions.elementToBeClickable(PrincipalAmt));
		//send values to the webelement
			PrincipalAmt.sendKeys(PA);
			Tennure.sendKeys(PER1);
			Period.selectByVisibleText(PER2);
		//click on calculate button	
			Thread.sleep(2);
			driver.findElement(By.id("fd-calculatorbt")).click();
			
			//validation
			Thread.sleep(2);
			if(Double.parseDouble(EXP_MV) == Double.parseDouble(Act_MV))
			{
				System.out.println("Actual and Expected Values are same...");
				ExcelUtils.setCellData(filePath, "Sheet1", ind, 5, "Passed");
				ExcelUtils.fillGreenColor(filePath, "Sheet1", ind, 5);
			}
			else
			{
				System.out.println("Actual and Expected Values are different...");
				ExcelUtils.setCellData(filePath, "Sheet1", ind, 5, "Failed");
				ExcelUtils.fillRedColor(filePath, "Sheet1", ind, 5);
			}
		}
		System.out.println("File has been Successfully Updated.....");
		driver.close();
	}

}
