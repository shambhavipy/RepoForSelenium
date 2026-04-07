package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment6 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		//maximize browser
		driver.manage().window().maximize();
		//launch the browser
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("iphone");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		driver.findElement(By.xpath("//button[@name='submit.addToCart' and @id='a-autoid-23-announce']")).click();
		driver.findElement(By.xpath("//a[@href='/cart?ref_=ox_ewc_ret_gtc_dsk_in']")).click();
		//driver.findElement(By.xpath("//span[@id='nav-cart-count' and @class='nav-cart-count nav-cart-0 nav-progressive-attribute nav-progressive-content']")).click();
		System.out.println(driver.findElement(By.xpath("//span[@aria-hidden='true' and text()='₹79,900.00']")));
		
		
	}

}
