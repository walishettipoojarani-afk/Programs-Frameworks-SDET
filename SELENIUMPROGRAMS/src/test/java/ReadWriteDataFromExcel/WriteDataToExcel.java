package ReadWriteDataFromExcel;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDataToExcel 
{

	public static void main(String[] args) throws IOException
	{
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Data");
		XSSFRow rows = sheet.createRow(0);
				rows.createCell(0).setCellValue("Name");
				rows.createCell(1).setCellValue("DOB");
				rows.createCell(2).setCellValue("Age");
				rows.createCell(3).setCellValue("College");
		XSSFRow rows1 = sheet.createRow(1);
				rows1.createCell(0).setCellValue("PQRS");
				rows1.createCell(1).setCellValue("30-01-1947");
				rows1.createCell(2).setCellValue(67);
				rows1.createCell(3).setCellValue("RLS BCA");
		XSSFRow rows2 = sheet.createRow(2);
				rows2.createCell(0).setCellValue("ABCD");
				rows2.createCell(1).setCellValue("05-11-1975");
				rows2.createCell(2).setCellValue(45);
				rows2.createCell(3).setCellValue("LINGARAJ");
		XSSFRow rows3 = sheet.createRow(3);
				rows3.createCell(0).setCellValue("QWERT");
				rows3.createCell(1).setCellValue("15-06-1989");
				rows3.createCell(2).setCellValue(39);
				rows3.createCell(3).setCellValue("GOGTE");
		XSSFRow rows4 = sheet.createRow(4);
				rows4.createCell(0).setCellValue("JKLM");
				rows4.createCell(1).setCellValue("29-09-1996");
				rows4.createCell(2).setCellValue(32);
				rows4.createCell(3).setCellValue("BHARTESH");
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\TestDataExcels\\myFile.xlsx");
		workbook.write(file);
		workbook.close();
		file.close();
		System.out.println("File has been Created");
	}

}
