package packageforTestAutomationSwagLabs;

import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import packageForPages.CartPage;
import packageForPages.CustomerInformationPage;
import packageForPages.HomePage;
import packageForPages.OrderConfirmationPage;
import packageForPages.OrderOverviewPage;
import packageForPages.ProductsPage;
import packageforAppUtilities.AppUtilities;
import packageforBaseTest.BaseTest;

public class SwagLabsFrameworkTest extends BaseTest
{
	
	@Test (groups = "Smoketest")
	public void purchaseSauceLabs() throws InterruptedException, IOException
	{
		HomePage homePage = new HomePage(driver);
		String Title = homePage.getTitle();
		Assert.assertEquals(Title, "Swag Labs", "Incorrect page loaded");
		homePage.setLoginCreds();
		
        ProductsPage productsPage = homePage.ClickOnLogin();
		AppUtilities.appUtil();
		productsPage.applySortUsingValue("hilo");
		//productsPage.getProductNames();
		productsPage.clickOnProductName("Sauce Labs Bike Light");
		productsPage.clickOnAddToCardBtn();
		productsPage.clickOnBackToProducts();
		productsPage.applySortUsingIndex(2);
		productsPage.clickOnProductName("Sauce Labs Onesie");
		productsPage.clickOnAddToCardBtn();
		
		CartPage cartPage = productsPage.clickOnGoToCart();
		System.out.println(cartPage.validateProductName());
		Assert.assertEquals(cartPage.validateProductName(),"Sauce Labs Bike Light", "Products do not match");
		
		CustomerInformationPage custInfoPage = cartPage.clickOnCheckout();
		Assert.assertEquals(custInfoPage.validatePageTitle(), "Checkout: Your Information", "Invalid Page");
		custInfoPage.setPersonalInfo("Mavurapu", "Praveen", "505467");
		
		OrderOverviewPage orderPage = custInfoPage.clickOncontinue();
		Assert.assertTrue(orderPage.validatePageTitle(), "Invalid Page");
		Assert.assertEquals(orderPage.validateSubtotalAmt(), "Item total: $17.98", "Incorrect total");
		
		OrderConfirmationPage confirmationPage = orderPage.clickOnFinishbtn();
		Assert.assertEquals(confirmationPage.verifyOrderMsg(), "Thank you for your order!", "Order not placed successfully");
		getScreenshot("Success");
		confirmationPage.clickOnBackHome();
		
		Assert.assertTrue(productsPage.verifyProductsElement(),"User is not redirected to the Products page!");
	}

//	@Test
//	public void checkLogin()
//	{
//		HomePage homePage = new HomePage(driver);
//		homePage.setLoginCreds();
//		homePage.ClickOnLogin();
//		
//	}
	
//	@Test
//	public void regressionTest()
//	{
//		HomePage homePage = new HomePage(driver);
//		homePage.setLoginCreds();
//		homePage.ClickOnLogin();
//		
//		ProductsPage productsPage = new ProductsPage(driver);
//		Assert.assertTrue(productsPage.isCartDisplayed(),"Login Failed");
//		productsPage.clickOnLogout();
//		
//	}
}
