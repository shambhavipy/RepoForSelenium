package Assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize browser
		driver.manage().window().maximize();
		
		//Navigate to application
		driver.get("https://demowebshop.tricentis.com/");
		
		//Capture source code & print 
		
		String code = driver.getPageSource();
		System.out.println(code);
		
		driver.quit();
		
		
		
	}

}
