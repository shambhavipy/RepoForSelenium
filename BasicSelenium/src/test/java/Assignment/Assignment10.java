package Assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		
		//maximize
		driver.manage().window().maximize();
		
		
		driver.get("https://the-internet.herokuapp.com/iframe");
		
	}

}
