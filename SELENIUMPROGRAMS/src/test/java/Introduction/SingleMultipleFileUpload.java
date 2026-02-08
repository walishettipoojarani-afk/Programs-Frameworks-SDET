package Introduction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingleMultipleFileUpload 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
	/*	driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\po370287\\Desktop\\text.txt");
		if(driver.findElement(By.xpath("//ul[@id='fileList']")).getText().equals("text.txt"))
		{
			System.out.println("File Uploaded Successfully :)");
		}
		else
		{
			System.out.println("File Upload Failed :(");
		}	*/
		
		String file1 = "C:\\Users\\po370287\\Desktop\\text.txt";
		String file2 = "C:\\Users\\po370287\\Desktop\\text1.txt";
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1 + "\n" + file2);
		System.out.println("How many files are uploaded? : "+ driver.findElements(By.xpath("//ul[@id='fileList']//li")).size());
	}

}
