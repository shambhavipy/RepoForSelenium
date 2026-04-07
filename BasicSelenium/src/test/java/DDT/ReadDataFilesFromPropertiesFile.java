package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadDataFilesFromPropertiesFile {

	public static void main(String[] args) throws IOException {
		
		//create object for FileInputStream class
		FileInputStream fis = new FileInputStream("./src/test/resources/commondata.properties");
		
		//Create file type object(properties file)
		Properties prop = new Properties();
	
	//load all the data into the scipt
		prop.load(fis);
		
		//call getProperty() and pass key as argument
		String URL = prop.getProperty("url");
		
		System.out.println(URL);
		
		
	}

}
