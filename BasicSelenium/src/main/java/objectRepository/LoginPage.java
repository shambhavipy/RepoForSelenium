package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebdriverUtility;

public class LoginPage {
			
	//Declaration
	@FindBy (xpath = "//form[@id='formSignIn']//input[1]")
	private WebElement Username;
	
	@FindBy (xpath = "//form[@id='formSignIn']//input[@id='pwd']")
	private WebElement Password;
	
	//Initialization
	@FindBy (xpath = "//button[text()='Sign in']") 
	private WebElement SignInButton;
	
	@FindBy (xpath = "//form[@id='formSignIn']/child::a")
	private WebElement ForgotPassword;
	
	@FindBy (xpath ="//div[text()='Physical Trades' and @class='title-box']")
	private WebElement PhysicalTrades;
	
	@FindBy (xpath = "//span[@class='x-btn-icon-el x-btn-icon-el-default-toolbar-small hamburger-menu-icon ']")
	private WebElement hamburgerMenu;
	
	@FindBy (xpath = "//span[@id='button-1155-btnEl']")
	private WebElement Oiloption;
	
	@FindBy (xpath = "//span[@id='button-1617-btnInnerEl']")
	private WebElement NewContract;
	
	@FindBy (xpath = "//select[@formcontrolname='dealType']")
	private WebElement DealType;
	
	@FindBy (xpath = "//option[text()='Third Party']")
	private WebElement ThirdParty;
	
	@FindBy (xpath = "//select[@class='form-control ng-pristine ng-valid ng-touched']")
	private WebElement ContractType;
	
	@FindBy (xpath = "//option[text()='Purchase']")
	private WebElement ContractTypeDropdown;
	
	@FindBy (xpath = "//label[text()='CP Name']")
	private WebElement CPname;
	
	@FindBy (xpath = "//select[@formcontrolname='cpProfileId']//option[text()='EXXON']")
	private WebElement CPnameDropdown;
	
	@FindBy (xpath = "//label[text()='Applicable Law/Contract']")
	private WebElement ApplicableLaw;
	
	@FindBy (xpath = "//select[@formcontrolname='applicableLawId']//option[text()='English Law']")
	private WebElement ApplicableLawDropdown;
	
	@FindBy (xpath = "//label[text()='Arbitration']")
	private WebElement Arbitration;
	
	@FindBy (xpath = "//select[@formcontrolname='arbitrationId']//option[text()='Arbitration Singapore']")
	private WebElement ArbitrationDropdown;
	
	@FindBy (xpath = "//label[text()='Final Payment Terms']")
	private WebElement FinalPaymentTerms;
	
	@FindBy (xpath = "//select[@formcontrolname='paymentTermId']//option[text()='15 days abfer BL']")
	private WebElement FinalPaymentTermsDropdown;
	
	public WebElement getContractTypeDropdown() {
		return ContractTypeDropdown;
	}

	public WebElement getCPnameDropdown() {
		return CPnameDropdown;
	}

	public WebElement getApplicableLawDropdown() {
		return ApplicableLawDropdown;
	}

	public WebElement getArbitrationDropdown() {
		return ArbitrationDropdown;
	}

	public WebElement getFinalPaymentTermsDropdown() {
		return FinalPaymentTermsDropdown;
	}

	public WebElement getSignInButton() {
		return SignInButton;
	}

	public WebElement getForgotPassword() {
		return ForgotPassword;
	}

	public WebElement getDealType() {
		return DealType;
	}

	public WebElement getThirdParty() {
		return ThirdParty;
	}

	
	//initialization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getUsername() {
		return Username;
	}

	public WebElement getPassword() {
		return Password;
	}

	public void loginApplication(String username, String password) {
		
		Username.sendKeys(username);
		Password.sendKeys(password);	
	}
	
	public void SignInButton() {
		SignInButton.submit();
	}
	
	public void PhysicalTrades() {
		PhysicalTrades.click();
	}
	
	public void SandWichButton() {
		hamburgerMenu.click();
	}
	
	WebdriverUtility Wutil = new WebdriverUtility();
	
	public void ClickOnOilOption(WebDriver driver) {	
		Wutil.toMouseHoverbyElement(driver , Oiloption );
	}
	
	public void NewContract() {
		NewContract.click();
	}
	
	
	
	
	
	
	

}

