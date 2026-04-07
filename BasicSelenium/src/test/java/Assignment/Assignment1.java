package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the chrome browser
		ChromeDriver driver = new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//get the URL
		driver.get("https://www.google.com/");
		
		Thread.sleep(5000);
		
		//maximize the browser
		//driver.manage().window().maximize();
		
		//Capture the title and print
		System.out.println(driver.getTitle());
		
		//Capture the current URL
		System.out.println(driver.getCurrentUrl());
		
		Thread.sleep(2000);
		//quit the browser
		driver.quit();
	}
}
