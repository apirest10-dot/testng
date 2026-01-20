package jan10;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadCelldata {

	public static void main(String[] args) throws Throwable{
		// read path of excel file
		FileInputStream fi = new FileInputStream("D:/MyFile.xlsx");
		//get wb from file
		XSSFWorkbook wb = new XSSFWorkbook(fi);
		//get sheet from wb
		XSSFSheet ws = wb.getSheet("Emp");
		//count no of rows in a sheet
		int rc = ws.getLastRowNum();
		System.out.println("No of rows are  "+rc);
		//gt row from sheet
		XSSFRow row = ws.getRow(4);
		//get each cell from fourth row
		XSSFCell fn =row.getCell(0);
		XSSFCell mn = row.getCell(1);
		XSSFCell ln = row.getCell(2);
		XSSFCell empid = row.getCell(3);
		String fname = fn.getStringCellValue();
		String mname = mn.getStringCellValue();
		String lname = ln.getStringCellValue();
		int eid = (int) empid.getNumericCellValue();
		System.out.println(fname+"    "+mname+"   "+lname+"    "+eid);
		fi.close();
		wb.close();

	}

}
