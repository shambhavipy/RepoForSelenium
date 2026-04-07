package ActionClassPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHold {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
		
		//launch brower
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		
		//maximize browser
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		WebElement element = driver.findElement(By.xpath("//div[@id='circle']"));
		
		Thread.sleep(2000);

		Actions action = new Actions(driver);
		Thread.sleep(2000);

		action.clickAndHold(element).release(element).perform();
		
	}

}
