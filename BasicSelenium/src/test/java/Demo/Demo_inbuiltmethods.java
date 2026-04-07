package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo_inbuiltmethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/radio?sublist=0");
		//driver.get("https://demoapps.qspiders.com/ui/checkbox?sublist=0");
		
		Thread.sleep(2000);
		String Tagname=driver.findElement(By.xpath("//input[@id='attended']")).getTagName();
		
		System.out.println(Tagname);
		
		//driver.findElement(By.xpath("//input[@id='domain_a']")).click();
		
	}

}
