package ActionClassPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Zepto {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		//zepto
		driver.get("https://www.zepto.com/search?query=Vegetables");
		
		driver.manage().window().maximize();
		
		//impicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		WebElement element = driver.findElement(By.xpath("//a[@href='/pn/lady-finger/pvid/abe657be-567e-4288-ba48-7ddd0a8a1271']"));
		
		//hard wait
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
		
		
		
		
		
		
	}

}
