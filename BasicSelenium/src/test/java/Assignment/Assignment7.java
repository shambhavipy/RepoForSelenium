package Assignment;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment7 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		//maximize browser
		driver.manage().window().maximize();
		//launch the browser
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//capture title 
		String capturetitle = driver.getTitle();
		System.out.println(capturetitle);
		//click on register link
		driver.findElement(By.xpath("//a[@class='ico-register']")).click();
		//capture URL
		System.out.println(driver.getCurrentUrl());
		//identify gender button
		driver.findElement(By.xpath("//input[@id='gender-female']")).click();
		//first name
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("Amitabh");
		//last name
		driver.findElement(By.xpath("//input[@id='LastName']")).sendKeys("Pandey");
		//Email text field
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("Amitabhpy@gmail.com");
		//password
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("Qwerty1234567");
		//confirm password
		driver.findElement(By.xpath("//input[@id='ConfirmPassword']")).sendKeys("Qwerty1234567");
		//register
		driver.findElement(By.xpath("//input[@name='register-button']")).click();
		//Print the title
		@Nullable
		String registerURL = driver.getCurrentUrl();
		System.out.println(registerURL);
		//Continue button
		driver.findElement(By.xpath("//input[@class='button-1 register-continue-button']")).click();
		//email link using xpath by axes
		WebElement EmailByAxes = driver.findElement(By.xpath("//span[@class='cart-label']/parent::a[@class='ico-cart']/parent::li/preceding-sibling::li/a[@class='account']"));
		System.out.println(EmailByAxes);
		
	}

}
