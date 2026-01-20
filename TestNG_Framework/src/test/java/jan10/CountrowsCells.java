package jan10;
import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
public class CountrowsCells {
public static void main(String[] args) throws Throwable{
		// read path of excel file
		FileInputStream fi = new FileInputStream("D:/MyFile.xlsx");
		//get wb from file
		XSSFWorkbook wb = new XSSFWorkbook(fi);
		//get sheet from wb
		XSSFSheet ws = wb.getSheet("Emp");
		//get first row sheet
		XSSFRow row = ws.getRow(0);
		//count no of rows from sheet
		int rc = ws.getLastRowNum();
		//count no of cells from row
		int cc = row.getLastCellNum();
		System.out.println("No of rows are::"+rc);
		System.out.println("No of cells are  "+cc);
		fi.close();
		wb.close();
		}

}
