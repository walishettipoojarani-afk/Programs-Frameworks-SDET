package ReadingPropertiesFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadPropertyFile 
{

	public static void main(String[] args) throws IOException 
	{
	//create property object	
		Properties property = new Properties();
	//get property file location path
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestDataExcels\\Config.Properties");
	//Loading the property file 
		property.load(file);
	//Reading the property file data
		String propUrl = property.getProperty("url");
		String propEmail = property.getProperty("email");
		String propPass = property.getProperty("password");
		String propOrdId = property.getProperty("orderid");
		String propCustId = property.getProperty("customerid");
		
		System.out.println(propUrl +"\n"+ propEmail +"\n"+ propPass +"\n"+ propOrdId +"\n"+ propCustId);
		
	//how to capture only keys from property file
	//there are 2 methods to collect Keys from Property file
	//Method -> 1 	
		Set<String> keys = property.stringPropertyNames();
		System.out.println(keys);
	//Method -> 2
		Set<Object> keys1 = property.keySet();
		System.out.println(keys1);
		
	//how to capture only Values from property file
		Collection<Object> values = property.values();
		System.out.println(values);
	}

}
