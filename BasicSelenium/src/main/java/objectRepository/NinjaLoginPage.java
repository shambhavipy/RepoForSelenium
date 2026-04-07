package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NinjaLoginPage {
	@FindBy (xpath = "//input[@id='username']")
	private WebElement Username;
	
	@FindBy (xpath = "//input[@id='inputPassword']")
	private WebElement Password;
	
	@FindBy (xpath = "//button[@class='btn btn-primary btn-lg btn-block']")
	private WebElement SignIn;
	
	@FindBy (xpath = "//span[text()='Create Campaign']")
	private WebElement CreateCampaign;
	
	@FindBy (xpath = "//input[@name='campaignId']")
	private WebElement CampaignID;
	
	@FindBy(xpath = "//input[@type='date']")
	private WebElement ExpectedCloseDate;
	
	@FindBy (xpath = "//input[@name='campaignName']")
	private WebElement CampaignName;
	
	@FindBy (xpath = "//input[@name='targetAudience']")
	private WebElement TargetAudience;
	
	@FindBy (xpath = "//input[@name='campaignStatus']")
	private WebElement CampaignStatus;
	
	@FindBy (xpath= "//label[text()='Description:']/following-sibling::textarea")
	private WebElement Description;
	
	@FindBy (xpath = "//input[@type='number']")
	private WebElement TargetSize;
	
	@FindBy (xpath = "//button[text()='Create Campaign']")
	private WebElement CreateCampaignButton;
	
	//initialiazation
	public NinjaLoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getUsername() {
		return Username;
	}

//	public void setUsername(WebElement username) {
//		Username = username;
//	}

	public WebElement getPassword() {
		return Password;
	}

//	public void setPassword(WebElement password) {
//		Password = password;
//	}
	
	public void loginApplication(String username, String password) {
		
		Username.sendKeys(username);
		Password.sendKeys(password);
		SignIn.click();
		
	}
	
	public void CreateCampaign() {
		
		//click on physical trade
		
		//click on sandwich icon
		
		//click on oil
		
		//click on create new contract button
		
		
		CreateCampaign.click();
	}
	
	public void  CampaignID(String ID) {
		CampaignID.sendKeys(ID);
	}
	
	public void ExpectedCloseDate() {
		ExpectedCloseDate.click();
	}
	
	public void campaignName(String name) {
		CampaignName.sendKeys(name);
	}
}
