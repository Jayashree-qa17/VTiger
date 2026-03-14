package Practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchExcelDataWithDataFormatter 
{

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	 {
		FileInputStream fis=new FileInputStream("C:\\Users\\jayas\\OneDrive\\Desktop\\Data.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("cars");
		Row r=sh.getRow(1);
		Cell c=r.getCell(2);
		DataFormatter df=new DataFormatter();
		String value = df.formatCellValue(c);
//		String value=c.getStringCellValue();//15
		System.out.println(value);
	
	 }

}
