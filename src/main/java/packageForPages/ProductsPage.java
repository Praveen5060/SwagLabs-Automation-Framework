package packageForPages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import packageforHelperUtilities.HelperUtility;

public class ProductsPage extends HelperUtility
{
	
	WebDriver driver;
	
	public ProductsPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".shopping_cart_container") 
	WebElement cartElement;
	
	@FindBy(xpath = "//select[@class='product_sort_container']")
	WebElement sortOptions;
	
	@FindBy(xpath = "//div[@class = 'inventory_item']")
	List<WebElement> shoppingElements;
	By productNameBy = By.xpath("./descendant::div[(@class='inventory_item_name ')]");
	
	@FindBy(xpath = "//button[@id='add-to-cart']")
	WebElement addToCartBtn;
	
	@FindBy(xpath = "//button[@id='back-to-products']")
	WebElement backToProductsBtn;
	
	@FindBy(xpath = "//div/a[@class='shopping_cart_link']")
	WebElement goToCart;
	
	@FindBy(xpath = "//div/span[@class='title']")
	WebElement productElement;
	
	public boolean isCartDisplayed()
	{
		return cartElement.isDisplayed();
	}
	
	public void applySortUsingValue(String option)
	{
		moveToElement(sortOptions);
		sortOptions.click();
		selectUsingValue(sortOptions, option);
	}
	
	public void applySortUsingIndex(int value)
	{
		moveToElement(sortOptions);
		sortOptions.click();
		selectUsingIndex(sortOptions, value);
	}
	
	public void getProductNames()
	{
		for(int i=0; i<shoppingElements.size(); i++)
		{
			System.out.println("product " + (i+1) + ":" + shoppingElements.get(i).findElement(productNameBy).getText());
		}
	}
	
	public void clickOnProductName(String prodName)
	{
		for(int i=0;i<shoppingElements.size();i++)
		{
			String productName = shoppingElements.get(i).findElement(productNameBy).getText();
			if(productName.equalsIgnoreCase(prodName))
			{
				WebElement productNameElement = shoppingElements.get(i).findElement(productNameBy);
				productNameElement.click();
				break;
			}
		}
	}
	
	public void clickOnAddToCardBtn()
	{
		addToCartBtn.click();
	}
	
	public void clickOnBackToProducts()
	{
		backToProductsBtn.click();
	}
	
	public boolean verifyProductsElement()
	{
		return productElement.isDisplayed();
		
	}
	
	public CartPage clickOnGoToCart()
	{
		goToCart.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	
	@FindBy(xpath = "//button[@id='react-burger-menu-btn']")
	WebElement menuBtn;
	
	@FindBy(xpath = "//a[@id='logout_sidebar_link']")
	WebElement logoutBtn;
	
	public void clickOnLogout()
	{
		menuBtn.click();
		logoutBtn.click();
	}

}
