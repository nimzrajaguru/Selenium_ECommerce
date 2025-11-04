package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;
	
	
	private By emailField = By.id("Email");
	private By passwordField = By.id("Password");
	private By loginButton = By.cssSelector("input[value='Log in']");
	private By logoutOption = By.linkText("Log out");
	private By loginPageLink = By.className("ico-login");
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public void clickLoginPage() {
		driver.findElement(loginPageLink).click();
	}
	
	public void enterEmail(String email) {
		driver.findElement(emailField).sendKeys(email);
	}
	
	public void enterPassword(String password) {
		driver.findElement(passwordField).sendKeys(password);
	}
	
	public void clickLogin() {
		driver.findElement(loginButton).click();
	}
	
	//verify if logout option is available
	public boolean isLogoutDisplayed() {
		return driver.findElements(logoutOption).size() > 0;
	}
	
	public void loginFunction(String email, String password) {
		clickLoginPage();
		enterEmail(email);
		enterPassword(password);
		clickLogin();
	}
	
}
