package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		//maximize browser
		driver.manage().window().maximize();
		//launch the browser
		driver.get("https://demoqa.com/select-menu");
		//demoapps-qspider URL for practice also I can consider
		//testautomationpractice.blogspot.com
		WebElement dropdown = driver.findElement(By.xpath("//select[@id='oldSelectMenu']"));
		Select sc = new Select(dropdown);
		
		//select object Index
		//sc.selectByIndex(4);
		
		//select using value attribute
		//sc.selectByValue("5");
		
		//select using visible text
		sc.selectByVisibleText("White");
		
		
		
		
	}
}
