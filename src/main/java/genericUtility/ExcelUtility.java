package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * @author jaya
 * @version 26-02-04
 */
 
public class ExcelUtility 
{    
/**
 * This  is a generic method to fetch single cell data from Excel file
 * @param sheetName
 * @param rowIndex
 * @param cellIndex
 * @return String
 * @throws EncryptedDocumentException
 * @throws IOException
 */
	 public String getSingleCellDataFromExcel(String sheetName, int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException
	 {
		 FileInputStream fis=new FileInputStream(IPathUtility.excelFilePath);
		 Workbook wb=WorkbookFactory.create(fis);
		 //Method chaining
		 Cell c=wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
		 DataFormatter df=new DataFormatter();
		 String value=df.formatCellValue(c);
		 return value;
		 
	 }
	 /**
	  * This is a generic method to fetch multiple data from Excel
	  * @param sheetName
	  * @param startRowIndex
	  * @param startCellIndex
	  * @return List
	  * @throws EncryptedDocumentException
	  * @throws IOException
	  */
	 
	 public List getMultipleDataFromExcel(String sheetName,int startRowIndex,int startCellIndex) throws EncryptedDocumentException, IOException
	 {
		 FileInputStream fis=new FileInputStream(IPathUtility.excelFilePath);
	     Workbook wb=WorkbookFactory.create(fis);
	     Sheet sh=wb.getSheet(sheetName);
	     List<String> a1=new ArrayList<String>();
	     DataFormatter df=new DataFormatter();
	     for(int i=startRowIndex;i<=sh.getLastRowNum();i++)
	     {
	    	    Row r= sh.getRow(i);
	    	    for(int j=startCellIndex;j<r.getLastCellNum();j++)
	    	    {
	    	    	  Cell c=r.getCell(j);
	    	    	  String value=df.formatCellValue(c);
	    	    	  a1.add(value);
	    	    	  
	    	    }
	     }
	   
	     return a1;
	 }
	 /**
	  * This is generic method to write data to ExcelFile 
	  * @param sheetName
	  * @param rowIndex
	  * @param cellIndex
	  * @param value
	  * @throws EncryptedDocumentException
	  * @throws IOException
	  */
	 
	 public void writeDataToExcelFile(String sheetName,int rowIndex,int cellIndex,String value) throws EncryptedDocumentException, IOException
	 {
		 FileInputStream fis=new FileInputStream(IPathUtility.excelFilePath);
         Workbook wb=WorkbookFactory.create(fis);
         Sheet sh = wb.getSheet(sheetName);
         Row r;
         try 
         {
        	   r= sh.getRow(rowIndex);
         }
         catch(NullPointerException n)
         {
        	  sh= wb.createSheet(sheetName);
        	  r = sh.createRow(rowIndex);
         }
         Cell c;
         try 
         {
        	  c= r.createCell(cellIndex);
         }
         catch(NullPointerException n)
         {
        	  r=sh.createRow(rowIndex);
        	  c= r.createCell(cellIndex);
         } 
	     c.setCellValue(value);
	     FileOutputStream fos=new FileOutputStream(IPathUtility.excelFilePath); 
	     wb.write(fos);
	 }
	 
			
}
