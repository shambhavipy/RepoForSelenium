package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TgaReadFileFromProp {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream("./src/test/resources/tga.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String URL = prop.getProperty("url");
		String Username = prop.getProperty("username");
		String Password = prop.getProperty("password");
		System.out.println(URL);
	
	}
}
