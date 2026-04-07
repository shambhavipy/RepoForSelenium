package Assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Flipkart {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		//flipkart 
		driver.get("https://www.flipkart.com/");
		
		//take screenshot
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("D:\\Bkp\\eclipse-workspace-selenium\\BasicSelenium\\screenshots\\login.png");
		FileHandler.copy(temp, dest);
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		driver.findElement(By.xpath("//body[@class='fk-modal-visible']/child::div[@class='mcO4kT RFBkxv']/descendant::span[@class='b3wTlE']")).click();
		

	}

}
