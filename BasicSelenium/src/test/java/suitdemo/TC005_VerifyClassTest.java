package suitdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC005_VerifyClassTest {

	@Test (groups = {"smoke", "regression"})
	public void LaunchBrowser() throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(10);
		
		driver.quit();
	}
}
