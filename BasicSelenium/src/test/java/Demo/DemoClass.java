package Demo;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DemoClass {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the brower.
		//create object for ChromeDriver Class.
		//ctrl+space for suggestions.
		
		//ChromeDriver driver = new ChromeDriver();
		
		WebDriver driver = new ChromeDriver();
		//WebDriver driver = new EdgeDriver();
		
		//navigate to the url
		driver.get("https://www.selenium.dev/");
		
		//get the title
		System.out.println(driver.getTitle());
		
		//get currenturl
		System.out.println(driver.getCurrentUrl());
		
		//capture the source code
		String sourcecode = driver.getPageSource();
		
		//print
		System.out.println(sourcecode);
		
		//Hard wait
		Thread.sleep(7000);
		
		//Capture only one session id
		
		String sessionID = driver.getWindowHandle();
		System.out.println(sessionID);
		
		//Capture all session id's
		Set<String> allsessionIDs = driver.getWindowHandles(); 
		
		//print
		System.out.println(allsessionIDs);
		
		//Hard wait
		Thread.sleep(7000);
		
		//closing the all browsers using quit
		driver.close();
		
	}

}
