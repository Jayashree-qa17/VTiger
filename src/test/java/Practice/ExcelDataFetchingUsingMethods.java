package Practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import genericUtility.ExcelUtility;

public class ExcelDataFetchingUsingMethods 
{
	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		ExcelUtility eutil=new ExcelUtility();
		String value1=eutil.getSingleCellDataFromExcel("cars",1,1);
		System.out.println(value1);
		//Audi output
		
		String value2=eutil.getSingleCellDataFromExcel("cars",1,3);
		System.out.println(value2);
		//empty string
		
		String value3=eutil.getSingleCellDataFromExcel("Flowers",1,1);
		System.out.println(value3);
		//empty string
	}

}
