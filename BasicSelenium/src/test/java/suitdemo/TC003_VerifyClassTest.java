package suitdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import objectRepository.NinjaLoginPage;

public class TC003_VerifyClassTest {

	@Test (groups = "regression")
	public void LaunchBrowser() throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(10);
		
//		NinjaLoginPage n = new NinjaLoginPage(driver);
//		
//		WebElement element = driver.findElement(By.xpath(""));
//		
//		//n.setUsername(element);
//		
//		driver.quit();
		
		
		
	}
}
