package ReadWriteDataFromExcel;


import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDynamicData 
{

	public static void main(String[] args) throws IOException
	{
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\TestDataExcels\\DynamicFile.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet();
		Scanner sc = new Scanner(System.in);
		System.out.println("How many Rows you want?");
		int noOfRows = sc.nextInt();
		System.out.println("How many Cells you want?");
		int noOfCells = sc.nextInt();
		for(int r=0;r<=noOfRows;r++)
		{
			System.out.println("Enter the value for Rows: ");
			XSSFRow rows = sheet.createRow(r);
			for(int c=0;c<noOfCells;c++)
			{
				XSSFCell cells = rows.createCell(c);
				System.out.println("Enter the value for C4ells: ");
				cells.setCellValue(sc.next());
			}
		}
		workbook.write(file);
		workbook.close();
		file.close();
		System.out.println("File has been created.....");
	}

}
