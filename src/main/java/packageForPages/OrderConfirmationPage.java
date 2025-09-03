package packageForPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import packageforHelperUtilities.HelperUtility;

public class OrderConfirmationPage extends HelperUtility
{
	WebDriver driver;
	
	public OrderConfirmationPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div/h2[@class='complete-header']")
	WebElement orderMsgElement;
	
	@FindBy(xpath = "//div/button[@name='back-to-products']")
	WebElement backHomeBtn;
	
	public String verifyOrderMsg()
	{
		String orderMsgString = orderMsgElement.getText();
		return orderMsgString;
	}
	
	public void clickOnBackHome()
	{
		backHomeBtn.click();
	}
}
