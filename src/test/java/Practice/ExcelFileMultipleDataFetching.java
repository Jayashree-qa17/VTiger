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

public class ExcelFileMultipleDataFetching {

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\jayas\\OneDrive\\Desktop\\Data.xlsx");
        Workbook wb=WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Multiple");
        int lastRowNum = sh.getLastRowNum();
        System.out.println(lastRowNum);
        DataFormatter df=new DataFormatter();
        for(int i=0;i<=lastRowNum;i++) 
        {
        	  Row r=sh.getRow(i);
        	  int lastCellNum = r.getLastCellNum();
        	  System.out.println(lastCellNum);
        	  for(int j=0;j<lastCellNum;j++)
        	  {
        		  Cell c=r.getCell(j);
        		  String value=df.formatCellValue(c);
        		  System.out.println(value+" ");
        	  }
        	  System.out.println();
        	  
        }
  
    }
}
