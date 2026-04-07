package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment5 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.firstcry.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[@tabindex='-1' and @href='https://www.firstcry.com/intelli/intellitots']")).click();
		driver.findElement(By.xpath("//button[@class='enquirybtn-overlay' and text()='Admission Enquiry']")).click();
		Thread.sleep(4000);
		String cu=driver.getCurrentUrl();
		System.out.println(cu);
		//driver.findElement(By.xpath("//label[text()='Parent/Guardian Name']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='parentName']")).sendKeys("Shambhavi Pandey");
		driver.findElement(By.xpath("//input[@placeholder='Mobile No.']")).sendKeys("9876543210");
		driver.findElement(By.xpath("//input[@placeholder='Pincode']")).sendKeys("560103");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='selectinputcommon selectedChildAge']/child::span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='selectinputcommon selectedChildAge dropdownOpen']/child::ul/child::li[2]")).click();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//div[@class='selectinputcommon selectedChildAge dropdownOpen']")).click();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//div[@class='J16SB_75 selectpro dropdown-open']/descendant::ul/child::li")).click();
		//driver.findElement(By.xpath("//div[@class='selectinputcommon']/../../descendant::div/child::div/label[@class='animated-label' and text()='Program']")).click();

		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='form-row-new']/descendant::img[@alt='Dropdown Arrow']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='selectinputcommon dropdownOpen']/descendant::li[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='input-row']/descendant::img[@alt='Dropdown Arrow']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='input-row']/descendant::li[text()=' HSR Layout ']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='J16SB_orange' and text()='Submit']")).click();
		
	}
}
