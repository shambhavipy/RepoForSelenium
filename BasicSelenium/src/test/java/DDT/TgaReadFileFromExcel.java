package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TgaReadFileFromExcel {
		public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
			
			FileInputStream fis = new FileInputStream("./src/test/resources/LoginPage.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			Sheet sheet = wb.getSheet("Sheet1");
			Row row = sheet.getRow(2);
			Cell cell = row.getCell(0);
			
			String value = cell.getStringCellValue();
			
			wb.close();
			WebDriver driver = new ChromeDriver();
			TgaReadFileFromProp trp = new TgaReadFileFromProp();
			
			Thread.sleep(6000);
			driver.findElement(By.xpath("//form[@id='formSignIn']//input[1]")).sendKeys("username");
			driver.findElement(By.xpath("//form[@id='formSignIn']//input[@id='pwd']")).sendKeys("password");
			
	}
}
