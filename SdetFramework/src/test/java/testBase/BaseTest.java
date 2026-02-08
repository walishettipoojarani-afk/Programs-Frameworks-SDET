package testBase;


import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.text.RandomStringGenerator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

//BaseClass is a collection of methods which can be used/called by multiple classes(resusable methods)
public class BaseTest 
{
	public WebDriver driver;
	ChromeOptions options = new ChromeOptions();
	EdgeOptions options1 = new EdgeOptions();
	public Logger logger;
	public Properties p;

	@BeforeClass(groups= {"Sanity","Regression","Master"})
	@Parameters({"os","browser"})
	public void setUpBrowser(String os, String br) throws IOException
	{
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p = new Properties();
		p.load(file);
		
		options.addArguments("--force-device-scale-factor=0.75");
		options1.addArguments("--force-device-scale-factor=0.75");
		
		switch(br.toLowerCase())
		{
			case "chrome" : driver = new ChromeDriver(options);break;
			case "edge" : driver = new EdgeDriver(options1);break;
			default : System.out.println("invalid browser....");return;
		}
		
		
		logger=LogManager.getLogger(this.getClass());
		
	//	driver.get("https://rahulshettyacademy.com/client/#/auth/login");
//Reading value from the config.properties file which is stored in src/test/resources		
		driver.get(p.getProperty("url")); 
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	public String randomString()
	{
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		//String generatedString = RandomStringGenerator.builder().withinRange('a', 'z').build().generate(5);
		return generatedString;
	}
	public String randomNum()
	{
		String generatedNum = RandomStringUtils.randomNumeric(10);
		//String generatedNum = RandomStringGenerator.builder().withinRange('0','9').build().generate(10);
		return generatedNum;
	}
	public String randomPass()
	{
		String generatedPass = RandomStringUtils.randomAlphanumeric(8, 12);
		//String generatedPass = RandomStringGenerator.builder().withinRange('0','9').withinRange('A','z').withinRange('!','*').build().generate(10);
		return generatedPass;
	}
	
	@AfterClass(groups= {"Sanity","Regression","Master"})
	public void tearDown()
	{
		driver.close();
	} 
}
