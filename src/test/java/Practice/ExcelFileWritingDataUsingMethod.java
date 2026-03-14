package Practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import genericUtility.ExcelUtility;

public class ExcelFileWritingDataUsingMethod {

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		ExcelUtility eutil=new ExcelUtility();
		eutil.writeDataToExcelFile("Subjects", 2, 2, "API");
		eutil.writeDataToExcelFile("Subjects", 3, 3, "API");
		eutil.writeDataToExcelFile("Subjects", 4, 4, "Corejava");
		eutil.writeDataToExcelFile("Courses", 2, 2, "FullStackDevelopment");
		
		
		
	}

}
