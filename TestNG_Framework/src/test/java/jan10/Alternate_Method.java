package jan10;
import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
public class Alternate_Method {
public static void main(String[] args) throws Throwable{
		//read path of excel file
		FileInputStream fi = new FileInputStream("D:/MyFile.xlsx");
		//get wb from file
		XSSFWorkbook wb = new XSSFWorkbook(fi);
		//get sheet from wb
		XSSFSheet ws = wb.getSheet("Emp");
		//count no of rows in sheet
		int rc =ws.getLastRowNum();
		System.out.println("No of rows::"+rc);
		//read any specific row cell data
		String fname = ws.getRow(7).getCell(0).getStringCellValue();
		String mname = ws.getRow(4).getCell(1).getStringCellValue();
		String lname = ws.getRow(6).getCell(2).getStringCellValue();
		int eid =(int) ws.getRow(1).getCell(3).getNumericCellValue();
		System.out.println(fname+"    "+mname+"   "+lname+"    "+eid);
		fi.close();
		wb.close();
		}
}
