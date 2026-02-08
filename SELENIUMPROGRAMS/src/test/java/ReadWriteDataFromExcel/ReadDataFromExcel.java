package ReadWriteDataFromExcel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataFromExcel
{

	public static void main(String[] args) throws IOException
	{
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestDataExcels\\Books.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
	//Rows index starts from 0	
		int noOfRows = sheet.getLastRowNum();
	//Cells/Columns index starts with 1
	//according to java even cell index starts from 0	
		int noOfCells = sheet.getRow(0).getLastCellNum();
		System.out.println("No of Rows :" + noOfRows);
		System.out.println("No of Cells :" + noOfCells);
		for(int row=0;row<=noOfRows;row++)
		{
			XSSFRow rows = sheet.getRow(row);
			
			for(int cell=0;cell<noOfCells;cell++)
			{
				XSSFCell cells = rows.getCell(cell);
				System.out.print(cells.toString()+"\t"+"\t");
				if(cells.toString().contains("Python"))
				{
					System.out.println("Python present in which Row: " +cells.getRowIndex());
				}
			}
			System.out.println();
		}
		workbook.close();
		file.close();
	}

}
