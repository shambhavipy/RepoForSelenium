package Demo;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		//maximize browser
		driver.manage().window().maximize();
		//launch the browser
		driver.get("https://demowebshop.tricentis.com/");
		
		//type cast driver reference into TakesScreenshot ref ts
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		//call getScreenshotAs()
		File temp = ts.getScreenshotAs(OutputType.FILE);
		
		//time stamp
		String time=LocalDateTime.now().toString().replace(":", "_");
		
		//create on permanent file- create object for file class
		File destination = new File("./screenshots/img"+time+".png");
		
		FileHandler.copy(temp, destination);
		
		
	}

}
