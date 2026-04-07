package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment7_9_SelectClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//Launch chrome browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//navigate to primegold group URL
		driver.get("https://www.primegoldgroup.com/");
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//div[@class='modal fade show']/descendant::button/child::img[@alt='close']")).click();
		
		Thread.sleep(4000);

		//click on Dealershippage link
		driver.findElement(By.xpath("//div[@class='navbar-collapse collapse main-nav']/descendant::li/a[@href='https://www.primegoldgroup.com/dealership']")).click();
		
		Thread.sleep(2000);
		
		WebElement benefits = driver.findElement(By.xpath("//a[@href='#benefits']"));
		
		Thread.sleep(3000);
		
		Actions act = new Actions(driver);
		act.scrollToElement(benefits).perform();
		
		benefits.click();
		
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.xpath("//div[@class='table-responsive']/child::table/descendant::td[text()='One Dealer Policy']/following-sibling::td[2]")).getText());
		
		driver.quit();

	}

}
