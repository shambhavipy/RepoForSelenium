package Assignment;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		//maximize browser
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		//Capture position of the browser
		Point position = driver.manage().window().getPosition();
		System.out.println(position);
		
		//Capture size of the browser
		Dimension size = driver.manage().window().getSize();
		System.out.println(size);
		
		//full screen
		driver.manage().window().fullscreen();
		
		Thread.sleep(3000);
		
		//Capture position again for full screen
		Point position2 = driver.manage().window().getPosition();
		System.out.println(position2);
		
		//Capture size of the browser
		Dimension size2 = driver.manage().window().getSize();
		System.out.println(size2);
		
		
		//set browser size/width/height
		Dimension di = new Dimension(773, 329);
		driver.manage().window().setSize(di);
		
		//set brower position x axis & y axis
		Point pos = new Point(600, 400);
		driver.manage().window().setPosition(position2);
		
		//capture & print the size of window
		Dimension size3 = driver.manage().window().getSize();
		System.out.println(size3);
		
		//capture & print the position of the window
		Point pos2 = driver.manage().window().getPosition();
		System.out.println(pos2);
		
		Thread.sleep(5000);
		//close all the browers
		driver.quit();
		
	}

}
