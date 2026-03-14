package Practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import genericUtility.ExcelUtility;

public class FetchMultipleDataFromExcelUsingMethod {

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		ExcelUtility eutil=new ExcelUtility();
		System.out.println(eutil.getMultipleDataFromExcel("Multiple", 0, 0));
	}

}
