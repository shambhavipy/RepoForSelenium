package Assignment;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment4 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//input[@class='search-box-text ui-autocomplete-input']")).click();
		driver.findElement(By.xpath("//input[@class='search-box-text ui-autocomplete-input']")).sendKeys("book");
		//driver.findElement(By.xpath("//input['class=button-1 search-box-button']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//a[text()='Health Book']")).click();
		String currentU = driver.getCurrentUrl();
		System.out.println(currentU);
		driver.findElement(By.xpath("//input[@class='button-1 add-to-cart-button']")).click();
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		driver.findElement(By.xpath("//input[@name='removefromcart']")).click();
		driver.findElement(By.xpath("//input[@value='Update shopping cart']")).click();
		String CartMessage=driver.findElement(By.xpath("//div[@class='order-summary-content']")).getText();
		System.out.println(CartMessage);
		driver.quit();
		
	}

}
