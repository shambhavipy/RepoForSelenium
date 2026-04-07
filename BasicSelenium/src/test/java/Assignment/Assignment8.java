package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Assignment8 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
	
		//navigate to primegold group URL
		driver.get("https://www.primegoldgroup.com/");
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//div[@class='modal fade show']/descendant::button/child::img[@alt='close']")).click();
		
		Thread.sleep(4000);
		
		
		
		driver.findElement(By.xpath("//a[@href='https://www.primegoldgroup.com/tmt-bars-price-list.php']")).click();
		
		Thread.sleep(3000);
		
		WebElement dropdown = driver.findElement(By.xpath("//select[@class='form-select']"));
		
		
		Select sc = new Select(dropdown);
		
		sc.selectByVisibleText("Karnataka");
		
		Thread.sleep(3000);
		driver.quit();
		
		
		
		
		

	}

}
