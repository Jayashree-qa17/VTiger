package Practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchDataFromExcelFile {

	public static void main(String[] args)throws EncryptedDocumentException, IOException 
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\jayas\\OneDrive\\Desktop\\Data.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Cars");
		Row r=sh.getRow(1);
		Cell c=r.getCell(1);
		
		// Getting string value
		String stringValue=c.getStringCellValue();
		System.out.println(stringValue);
		
		//Getting Numeric value
		Cell c1=r.getCell(2);
		double numericValue=c1.getNumericCellValue();
		System.out.println(numericValue);
		
//		// IllegalStateException -When we try to get numeric value in String or viceversa 
//		String nonString=c1.getStringCellValue();
//		System.out.println(nonString);
//		
//		double nonNumeric=c.getNumericCellValue();
//		System.out.println(nonNumeric);
		
		//NullPointerException when pointing to empty cell and empty row
		
//		// When complete row is empty
//		Row r3=sh.getRow(3);
//		Cell c0=r3.getCell(0); // getting exception here because entire row is empty
//		String emptyRow=c0.getStringCellValue();
//		System.out.println(emptyRow);
		
		//When only fetching cell is empty
		Row r5=sh.getRow(5);
		Cell c2 =r5.getCell(0); // getting exception here because entire row is empty
		String emptyCell=c2.getStringCellValue();
		System.out.println(emptyCell);
		
		
	}

}
