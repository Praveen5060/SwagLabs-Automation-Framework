package packageForPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "input[id='user-name']") WebElement usernameElement;
	@FindBy(css = "input[id='password']") WebElement passwordElement;
	@FindBy(xpath = "//input[@id='login-button']") WebElement loginBtn;
	
	public String getTitle()
	{
		String pageTitle = driver.getTitle();
		return pageTitle;
	}
	
	public void setLoginCreds()
	{
		usernameElement.sendKeys("standard_user");
		passwordElement.sendKeys("secret_sauce");
	}
	
	public ProductsPage ClickOnLogin()
	{
		loginBtn.click();
		ProductsPage productsPage = new ProductsPage(driver);
		return productsPage;
	}

}
