package Practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WritingDataToPropertyFile {

	public static void main(String[] args) throws IOException 
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\jayas\\OneDrive\\Desktop\\Data.properties.txt");
		Properties prop=new Properties();
		prop.load(fis);
		prop.setProperty("email", "robin@gmail.com");
		FileOutputStream fos=new FileOutputStream("C:\\Users\\jayas\\OneDrive\\Desktop\\Data.properties.txt");
		prop.store(fos, "email updated");

	}

}
