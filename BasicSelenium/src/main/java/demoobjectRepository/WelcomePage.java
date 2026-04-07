package demoobjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
		
	@FindBy (id = "small-searchterms")
	private WebElement SearchTextField;
	
	@FindBy(xpath = "//input[@class='button-1 search-box-button']")
	private WebElement SearchButton;
	
	//initialization
	public WelcomePage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	//getters
	public WebElement getSearchTextField() {
		return SearchTextField;
	}
	public WebElement getSearchButton() {
		return SearchButton;
	}
	
	
	public void loginApplication() {
		
	}
	
}
