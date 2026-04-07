package testngdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

import genericUtility.WebdriverUtility;

public class DemoTestng {

	// default priority value is 0
	//default invocationCount=1
	//default value threadPoolSize =0
	//enabled default vlaue is true 
	
	@Test () 
	public void Login() throws InterruptedException {
		//System.out.println("Hi from java");
		//printing statement in the testng
		Reporter.log("login", true);
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.quit();
	}
	
	@Test(dependsOnMethods = "Login")
	
	public void searchProduct() {
		Reporter.log("search product",true);
	}
	
	@Test ()
	public void addtocart() {
		Reporter.log("add to cart", true);
	}

	@Test()
	public void logout() {
		Reporter.log("logout", true);
	}
}
