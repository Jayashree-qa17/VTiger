package Practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileWritingData 
{

	public static void main(String[] args) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\jayas\\OneDrive\\Desktop\\Data.xlsx");
         Workbook wb=WorkbookFactory.create(fis);
         
         //1. creating new sheet
//         Sheet sh= wb.createSheet("Actress");
//         Row r=sh.createRow(1);
//         Cell c=r.createCell(1);
//         c.setCellValue("Samanta");
//         FileOutputStream fos=new FileOutputStream("C:\\Users\\jayas\\OneDrive\\Desktop\\Data.xlsx"); 
//	       wb.write(fos);
	     
	     //2. changing the already existing sheet in excel file
	     Sheet sh1=wb.getSheet("Companies");
	     Row r1=sh1.createRow(1);
	     Cell c1=r1.createCell(1);
	     c1.setCellValue("Qspider");
	     FileOutputStream fos=new FileOutputStream("C:\\Users\\jayas\\OneDrive\\Desktop\\Data.xlsx"); 
	     wb.write(fos);
	     
	}

}
