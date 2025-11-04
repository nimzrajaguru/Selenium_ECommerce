package tests;


import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductPage;
import utilities.WaitHelper;


public class AddToCartTest extends BaseTest{

	@Test
	public void testAddItemToCart() throws InterruptedException {
		
		
		test = extent.createTest("Test add to cart function - laptop purchase flow");
		
		WaitHelper wait = new WaitHelper(driver);
		ProductPage productPage = new ProductPage(driver, wait);
		String total;
		
		try {
		
			test.info("Starting login process..");
			
		//login
		LoginPage loginPage = new LoginPage(driver);
		loginPage.loginFunction(prop.getProperty("email"), prop.getProperty("password"));
		System.out.println("Logged in successfully");

		// Wait until search box is visible
        wait.waitForElementToBeVisible(productPage.getSearchBoxLocator());
		
		//search and add item to cart
        wait.waitForElementToBeVisible(productPage.getSearchBoxLocator());
        test.info("Search box is visible");
        
        productPage.searchProduct("laptop");
        test.info("Product searched: laptop");
        
		wait.waitForElementToBeVisible(productPage.getAddtoCartLocator());
		productPage.addFirstItemToCart();
		System.out.println("Product added to cart");
		test.info("Clicked add to cart option of the first search result");
		
		//validate success message
		wait.waitForElementToBeVisible(productPage.getSuccessMessageBox());
		Assert.assertTrue(productPage.isSuccessMessageDisplayed(),"Success message not displayed");
		String successMessage = productPage.getSuccessMessage();
		Assert.assertTrue(successMessage.contains("added"), "Unexpected message displayed" + successMessage);
		System.out.println("Success message:" + successMessage);
		test.pass("Product successfully added to cart: " + successMessage);
		
		//verify the cart
		productPage.openShoppingCart();
		test.info("Opened the shopping cart");
		
		List<String> cartProducts = productPage.getProductsInCart();
		
		boolean found = cartProducts.stream().anyMatch(name -> name.contains("Laptop"));
		
		Assert.assertTrue(found,"Product not found in cart");
		test.pass("Verified product in the cart: " + cartProducts);
		
		//update the cart
		productPage.updateQuantity(2);
		test.info("Update product quantity to 2");
		
		total = productPage.getTotalPrice();
		System.out.println("Total product price after update: " + total);
		test.pass("Total price after update: "+ total);
		
		
		}catch(Exception e) {
			test.fail("Add to cart test failed due to: " + e.getMessage());
			throw e;
		}
		
		
	}
	
}
