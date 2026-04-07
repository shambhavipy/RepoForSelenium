package ActionClassPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/frames");
	
		Thread.sleep(5000);
		//main page
		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
		
		//Frame1
		WebElement frame1 = driver.findElement(By.xpath("//iframe[@id='frame1']"));
		
		driver.switchTo().frame(frame1);
		
		//main page
		driver.switchTo().parentFrame();
		String mainPage = driver.findElement(By.xpath("//h1[text()='Frames']")).getText();
		
		System.out.println(mainPage);
		
		//Frame2
		driver.switchTo().frame(1);
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());
		
		//main page
		driver.switchTo().defaultContent();
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
					
	}

}
