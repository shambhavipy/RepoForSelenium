package manageMethods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMethods {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.selenium.dev/");
		Thread.sleep(5000);
		driver.navigate().forward();
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		driver.navigate().refresh();
		
		//navigate to URL using ToString() method
		driver.navigate().to("https://www.selenium.dev/");
		
		//navigate to URL using To(URL url)
		
		
		URL url = new URL("https://www.selenium.dev/");
		driver.navigate().to(url);
		
	
		
	}

}
