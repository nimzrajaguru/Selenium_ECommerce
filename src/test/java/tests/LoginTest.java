package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest extends BaseTest{
	
	@Test
	public void testValidLogin() {
		test=extent.createTest("Test user login");
		
		try {
			test.info("Starting login process..");
		
		LoginPage loginPage = new LoginPage(driver);
		test.info("Navigate to login page");
		
		loginPage.loginFunction(prop.getProperty("email"), prop.getProperty("password"));
		test.info("Entered email and password and clicked login");
		
		boolean isLoggedIn = loginPage.isLogoutDisplayed();
		Assert.assertTrue(isLoggedIn,"Login Failed: Logout option not found!");
		System.out.println("Login Successful!");
		
		
		}catch(Exception e){
			test.fail("Login test failed due to: " + e.getMessage());
			throw e;
		}
	}
	
}
