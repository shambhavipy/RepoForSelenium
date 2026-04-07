package manageMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Maximize_methods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		
		//maximize browser
		driver.manage().window().maximize();
		
		Dimension size = driver.manage().window().getSize();
		
		System.out.println(size);
		
		//minimize browser
		driver.manage().window().minimize();
		driver.manage().window().fullscreen();
		
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
		Point position = driver.manage().window().getPosition();
		System.out.println(position);
		
		//set browser size
		
		Dimension d = new Dimension(100, 100);
		driver.manage().window().setSize(d);
		
		Thread.sleep(3000);
		
		Point point = new Point(400,500);
		
		driver.manage().window().setPosition(point);
		
		//navigate
		
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		Thread.sleep(2000);
		driver.navigate().refresh();
		
	}

}
