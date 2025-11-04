package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.CheckOutPage;
import pages.LoginPage;
import pages.ProductPage;
import utilities.WaitHelper;

public class CheckOutTest extends BaseTest{

	private WaitHelper wait;
	private ProductPage productPage;
	private CheckOutPage checkOutPage;
	private LoginPage loginPage;
	
	@BeforeMethod
	public void prepareCart() {
		
		test = extent.createTest("Test product checkout flow - cart preperation");
		test.info("Preapre cart to checkout"); 
		
		 try {
			 loginPage = new LoginPage(driver);
			 wait = new WaitHelper(driver);
			 productPage = new ProductPage(driver, wait);
		 
		test.info("Login with email and password");
		loginPage.loginFunction(prop.getProperty("email"),prop.getProperty("password"));	
		test.pass("Login successful");
		
		test.info("Search for laptop");
		productPage.searchProduct("Laptop");
		
		test.info("Adding first search result to cart");
		productPage.addFirstItemToCart();
		
		test.info("Opening the shopping cart");
		productPage.openShoppingCart();
		
		test.info("Update item quantity");
		productPage.updateQuantity(2);
		
		test.info("Shipping estimates are set");
		productPage.estimateShipping("United States", "Alabama", "123Code");
		
		test.info("Agreeing to Terms of services");
		productPage.agreeToTerms();
		
		productPage.clickCheckout();
		System.out.println("Shipping estimated and ready for checkout");
		
		test.pass("Cart is ready to be checked out");
		
		 }catch(Exception e){
			 test.fail("Add to cart flow failed due to: " + e.getMessage());
				throw e;
		 }
	}
	
	@Test
	public void testCheckoutFunction() {
		 
		test = extent.createTest("Test product checkout flow");
		
		checkOutPage = new CheckOutPage(driver, wait);
		 
		 try {
			 
			 test.info("Entering billing address");
		checkOutPage.enterBillingAddress("Nimesha", "Rajaguru","nimzrajaguru@gmail.com", "Nimesha's company",
				"United States", "Alabama", "111222333", "111222333444","60094", "EastCoast1","East Coast 2", 
				"Alabama city");
		
		test.info("Entering shipping address");
		checkOutPage.enterShippingAddress("United States");

		test.info("Selecting shipping method");
		checkOutPage.selectShippingMethod();
		
		test.info("Selecting payment method");
		checkOutPage.selectPaymentMethod();
		
		test.info("Entering payment details for credit card option");
		checkOutPage.enterPaymentInfo("Visa", "123", "2025", "01", "4242424242424242", "Nimesha Rajaguru");
		
		test.info("Confirming the order");
		checkOutPage.confirmOrder();
		
		String orderId = checkOutPage.getOrderNumber();
		System.out.println("Order placed successfully: " + orderId);
		test.pass("Order successfully placed with order Id: "+ orderId);
		
		
		 }catch(Exception e) {
			 test.fail("CheckOut flow test failed due to: " + e.getMessage());
				throw e;
			 
		 }
	}
}
