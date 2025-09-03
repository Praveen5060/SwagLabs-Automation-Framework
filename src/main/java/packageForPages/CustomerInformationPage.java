package packageForPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import packageforHelperUtilities.HelperUtility;

public class CustomerInformationPage extends HelperUtility
{
	
	WebDriver driver;
	
	public CustomerInformationPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div/span[contains(@class,'title')]")
	WebElement pageTitleElement;
	
	@FindBy(xpath = "//input[@id='first-name']")
	WebElement firstNameElement;
	
	@FindBy(xpath = "//input[@id='last-name']")
	WebElement lastNameElement;
	
	@FindBy(xpath = "//input[@id='postal-code']")
	WebElement postalCodeElement;
	
	@FindBy(xpath = "//input[@id='continue']")
	WebElement continueBtn;
	
	public String validatePageTitle()
	{
		String pageTitle = pageTitleElement.getText();
		return pageTitle;
	}
	
	public void setPersonalInfo(String fname,String lname,String pcode)
	{
		firstNameElement.sendKeys(fname);
		lastNameElement.sendKeys(lname);
		postalCodeElement.sendKeys(pcode);
	}
	
	public OrderOverviewPage clickOncontinue()
	{
		continueBtn.click();
		OrderOverviewPage orderPage = new OrderOverviewPage(driver);
		return orderPage;
	}

	
}
