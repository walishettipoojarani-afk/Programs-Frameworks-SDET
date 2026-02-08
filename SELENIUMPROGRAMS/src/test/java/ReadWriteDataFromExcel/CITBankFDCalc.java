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

public class CITBankFDCalc {

	public static void main(String[] args) throws IOException, InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator?ef_id=EAIaIQobChMIupmxx5ntjwMVSEb_AR1fChRzEAAYAyAAEgJrxvD_BwE:G:s&gad_source=1&gad_campaignid=20708059672");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		
		String filePath = System.getProperty("user.dir")+"\\TestDataExcels\\CITBank.xlsx";
		
	//Close cookie banner
		driver.findElement(By.id("onetrust-close-btn-container")).click();
	//Get all web elements
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mat-input-0")));
		WebElement Deposite = driver.findElement(By.id("mat-input-0"));
		WebElement Months = driver.findElement(By.id("mat-input-1"));
		Thread.sleep(2);
		WebElement Interest = driver.findElement(By.id("mat-input-2"));
		WebElement matSelectEle = driver.findElement(By.id("mat-select-0"));
				
	//call ExcelUtils class to get rows
		int Rows = ExcelUtils.getRowCount(filePath, "Sheet1");
		for(int ind=1;ind<=Rows;ind++)
		{
		//Clear previous values		
			Deposite.clear();
			Months.clear();
			Interest.clear();
		//Get test data from Excel	
			String deposit  = ExcelUtils.getCellData(filePath, "Sheet1", ind, 0);
			String months   = ExcelUtils.getCellData(filePath, "Sheet1", ind, 1);
			String interest = ExcelUtils.getCellData(filePath, "Sheet1", ind, 2);
			String compound = ExcelUtils.getCellData(filePath, "Sheet1", ind, 3);
			String MValue = ExcelUtils.getCellData(filePath, "Sheet1", ind, 4);
			
		//Fill input fields		
			Deposite.sendKeys(deposit);
			Months.sendKeys(months);
			Interest.sendKeys(interest);
			
		//Select option from mat-select dropdown	
			selectMatSelectOption(driver, wait, matSelectEle, compound);
			
		//Click submit button	
			driver.findElement(By.id("CIT-chart-submit")).click();
			
		//Wait for result to load and get the calculated value
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("displayTotalValue")));
            String AValue = driver.findElement(By.id("displayTotalValue")).getText()
                    .replaceAll(",", "").replaceAll("\\$", "");	
            
         //Compare values and update Excel    
			if(Double.parseDouble(MValue) == Double.parseDouble(AValue))
			{
				System.out.println("Expected and Actual values are same...");
				ExcelUtils.setCellData(filePath, "Sheet1", ind, 6, "Passed");
				ExcelUtils.fillGreenColor(filePath, "Sheet1", ind, 6);
			}
			else
			{
				System.out.println("Expected and Actual values are different...");
				ExcelUtils.setCellData(filePath, "Sheet1", ind, 6, "Failed");
				ExcelUtils.fillRedColor(filePath, "Sheet1", ind, 6);
			}
		}
		System.out.println("File has been updated....");
		driver.close();
	}
	
	public static void selectMatSelectOption(WebDriver driver, WebDriverWait wait, 
            WebElement matSelect, String optionText) 
	{
        // Click to open the mat-select dropdown
        matSelect.click();
        
        // Wait for mat-option to appear and click it
        WebElement option = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//mat-option[contains(., '" + optionText + "')]")
            )
        );
        option.click();

	}
}
