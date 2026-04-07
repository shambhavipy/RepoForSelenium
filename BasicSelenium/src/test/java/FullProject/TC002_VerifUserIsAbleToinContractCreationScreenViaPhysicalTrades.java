package FullProject;

import org.testng.annotations.Test;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import genericUtility.FileUtility;
import genericUtility.WebdriverUtility;
import objectRepository.LoginPage;

public class TC002_VerifUserIsAbleToinContractCreationScreenViaPhysicalTrades {
	
	@Test
	public void TC001_VerifUserIsAbleToCreateContractTest1() throws IOException {
		// TODO Auto-generated method stub
		
		//create object
		WebdriverUtility wUtil = new WebdriverUtility();
        FileUtility fUtil = new FileUtility();
        
        
        //read data to launch URL and read data for username & password
        String Url = fUtil.readDataFromPropertiesFile("url");
        String Username = fUtil.readDataFromPropertiesFile("username");
        String Password = fUtil.readDataFromPropertiesFile("password");
        
        //launch browser
        WebDriver driver = new ChromeDriver();
        
      //maximize browser
        wUtil.toMaximize(driver);
        
        //implicit wait
        wUtil.toImplicitlywait(driver, 4);
       // wUtil.toWaitExplicitly(driver, 7).until(ExpectedConditions.visibil)
        
      //get chromedriver
        driver.get(Url);
        
        //implicit wait
        wUtil.toImplicitlywait(driver, 7);
        
        //create object for login object repo
        	LoginPage loginP = new LoginPage(driver);
    		loginP.loginApplication(Username, Password);
    		loginP.SignInButton();
    		
    		 //implicit wait
        wUtil.toImplicitlywait(driver, 4);
    		
    		//create object for LoginPage
    		LoginPage login = new LoginPage(driver);
    		login.PhysicalTrades();
    		
    		wUtil.toImplicitlywait(driver, 5);
    		
    		//Transfer the condtrol
    		
    		wUtil.driverControl(driver, "Physical");
 
    		 //implicit wait
         wUtil.toImplicitlywait(driver, 4);
    		
    		login.SandWichButton();
    		
    		login.ClickOnOilOption(driver);
    		
    		wUtil.toSelectbyIndex(login.getThirdParty(), 2);
    		
    		login.getContractTypeDropdown();
    		login.getApplicableLawDropdown();
    		login.getDealType();
    		login.getArbitrationDropdown();
    		login.getFinalPaymentTermsDropdown();
    		login.getCPnameDropdown();
    		
    	
    		
	}
}
