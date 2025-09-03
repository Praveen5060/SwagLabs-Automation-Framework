package packageForPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import packageforHelperUtilities.HelperUtility;

public class OrderOverviewPage extends HelperUtility
{
	
	WebDriver driver;
	
	public OrderOverviewPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath = "//div/span[@class='title']")
	WebElement pageTitleElement;
	
	@FindBy(xpath = "//div[@class='summary_subtotal_label']")
	WebElement subTotalAmt;
	
	@FindBy(xpath = "//button[@id='finish']")
	WebElement finishBtn;
	
	public boolean validatePageTitle()
	{
		return pageTitleElement.isDisplayed();
	}
	
	public String validateSubtotalAmt()
	{
		String subTotalValue = subTotalAmt.getText();
		return subTotalValue;
	}
	
	public OrderConfirmationPage clickOnFinishbtn()
	{
		finishBtn.click();
		OrderConfirmationPage confirmationPage = new OrderConfirmationPage(driver);
		return confirmationPage;
	}

}
