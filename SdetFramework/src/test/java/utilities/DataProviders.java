package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders 
{
	@DataProvider(name = "LoginData")
	public String[][] getData() throws IOException
	{
		String path = ".\\testData\\LoginData.xlsx"; //taking xl file from testData and storing in path variable
		ExcelUtility xlutil = new ExcelUtility(path); //creating an object for ExcelUtility class created in utilities package
		int totalRows = xlutil.getRowCount("Sheet1");
		int totalColumns = xlutil.getCellCount("Sheet1", 1);
		
		String logindata[][] = new String[totalRows][totalColumns];
		for(int i=1;i<=totalRows;i++) //starting from index 1, bcoz 0th row is header 
		{
			for(int j=0;j<totalColumns;j++) 
			{
			//getCellData from xlsheet sheet1,1strow,0thcolumnn and	
			//storing those values in 2d-array[0,0] so i-1 and j	
				logindata[i-1][j]=xlutil.getCellData("Sheet1", i, j);
			}
		}
		return logindata; //returning 2d array
	}
	
	
	
	
	
/*	public Object[][] dataprovider()
	{
		Object data[][] = { //(String fn, String ln, String eml, String pn, String opt, String gen, String pass)
							{"qwert","poiuytr","qwert@gmail.com","9876543211","Student","Male","Qwerty@123"},
							{"rahul","shetty","rahulshetty@gmail.com","8765432198","Doctor","Female","rahulsheety@123"},
							{"oknmlp","plmnkoijb","plmnko@gmail.com","9123456789","Engineer","Female","plmnko@123"},
							{"qazxsw","wsxzaq","qazwsx@gmail.com","8123456789","Scientist","Male","qazxsw@123"},
							{"rahul","shetty","rahulshetty@gmail.com","8976543219","Doctor","Female","rahulsheetyacademy@123"}
						  };
		return data;
	} */
}
