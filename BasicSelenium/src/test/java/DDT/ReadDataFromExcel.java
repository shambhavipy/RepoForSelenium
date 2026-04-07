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

import demoobjectRepository.WelcomePage;
import genericUtility.FileUtility;

public class ReadDataFromExcel {

	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileUtility fUtil = new FileUtility();
		String URL = fUtil.readDataFromPropertiesFile("url");
		String TESTDATA = fUtil.reaDataFromExcelFile("Sheet1", 1, 0);
		
		
		WebDriver driver = new ChromeDriver();
		driver.get(URL);
		
		WelcomePage welpage = new WelcomePage(driver);
		welpage.getSearchTextField().sendKeys(TESTDATA);
		welpage.getSearchButton().click();
		
	}
}
