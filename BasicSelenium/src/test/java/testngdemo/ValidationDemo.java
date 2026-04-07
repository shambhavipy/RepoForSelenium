package testngdemo;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidationDemo {
	
	@Test
	
	public void validateDemo() {
		
		String ExpectedResult = "Welcome to our store";
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		
		//validate welcome page
		String ActualResult =driver.findElement(By.xpath("//h2[contains(text(),'Welcome to our store')]")).getText();
		
		System.out.println(ExpectedResult);
		System.out.println(ActualResult);
		
		Assert.assertEquals(ActualResult, ExpectedResult);
		
		
	}

}
