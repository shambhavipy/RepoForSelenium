package ActionClassPractice;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Excalidraw {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://unifiedportal-mem.epfindia.gov.in/memberinterface/");
		driver.manage().window().maximize();
		
		//impicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Launch URL
		driver.get("https://unifiedportal-mem.epfindia.gov.in/memberinterface/");
		
		WebElement element = driver.findElement(By.xpath("//input[@id='password']"));
		
		Thread.sleep(2000);

		WebElement ele = driver.findElement(By.xpath("//i[@class='fa fa-eye toggle-password']"));
		
		Actions act = new Actions(driver);
		
		Thread.sleep(2000);
		
		//act.click(element).sendKeys("qwerty1234@").doubleClick(ele).perform();
		act.click(element).sendKeys("qwerty1234@").clickAndHold(ele).perform();
		
		
		
	
		
		
		
	}

}
