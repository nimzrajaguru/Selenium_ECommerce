package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import utilities.WaitHelper;

public class ProductPage {

	WebDriver driver;
	WaitHelper wait;
	
	private By searchBox = By.id("small-searchterms");
	private By searchButton = By.cssSelector("input[value='Search']");
	private By addToCartOption = By.cssSelector("input[value='Add to cart']");
	private By shoppingCartButton = By.linkText("Shopping cart");

	private By successMessage = By.cssSelector(".bar-notification.success");
	private By cartProducts = By.cssSelector("div.order-summary-content table.cart .product-name");
	private By updateQuantity = By.cssSelector(".qty-input");
	private By updateCart = By.name("updatecart");
	private By totalPrice = By.cssSelector(".product-price.order-total");
	
	//shipping and checkout 
	private By countryDropdown = By.id("CountryId");
	private By stateDropdown = By.cssSelector(".state-input");
	private By postCode = By.className("zip-input");
	private By estimateShipping = By.name("estimateshipping");
	private By termsOfService = By.id("termsofservice");
	private By checkOutButton = By.id("checkout");
	
	
	public ProductPage(WebDriver driver,WaitHelper wait) {
		this.driver = driver;
		this.wait = wait;
	}
	
	public void searchProduct(String productName) {
		driver.findElement(searchBox).clear();
		driver.findElement(searchBox).sendKeys(productName);
		driver.findElement(searchButton).click();
	}
	
	public void addFirstItemToCart() {
		driver.findElement(addToCartOption).click();
	}
	
	public boolean isSuccessMessageDisplayed() {
		return driver.findElement(successMessage).isDisplayed();
	}
	
	public String getSuccessMessage() {
		return driver.findElement(successMessage).getText();
	}
	
	public void openShoppingCart() {
		driver.findElement(shoppingCartButton).click();
	}
	
	public List<String> getProductsInCart() {
		
		List<WebElement> products = driver.findElements(cartProducts);
		
		List<String> productNames = new ArrayList<>();
		for(WebElement product: products) {
			productNames.add(product.getText().trim());
		}
		
		return productNames;
	}
	
	public void updateQuantity(int newQuantity) {
		driver.findElement(updateQuantity).clear();
		driver.findElement(updateQuantity).sendKeys(String.valueOf(newQuantity));
		driver.findElement(updateCart).click();
	}
	
	public String getTotalPrice() {
		return driver.findElement(totalPrice).getText();
		
	}
	
	
	public void estimateShipping(String country, String state, String post) {
		wait.waitForElementToBeVisible(countryDropdown);
		
		Select countrySelect = new Select(driver.findElement(countryDropdown));
		countrySelect.selectByVisibleText(country);
		
		Select stateSelect = new Select(driver.findElement(stateDropdown));
		stateSelect.selectByVisibleText(state);
		
		driver.findElement(postCode).clear();
		driver.findElement(postCode).sendKeys(post);
		
		driver.findElement(estimateShipping).click();
	}
	
	public void agreeToTerms() {
		if(!driver.findElement(termsOfService).isSelected()) {
			driver.findElement(termsOfService).click();
		}
	}
	
	
	public void clickCheckout() {
		driver.findElement(checkOutButton).click();
	}
	
	//getters for waits
	
	public By getSearchBoxLocator() {
		return searchBox;
	}
	
	public By getAddtoCartLocator() {
		return addToCartOption;
	}
	
	public By getSuccessMessageBox() {
		return successMessage;
	}
	
	public By getCartProducts() {
		return cartProducts;
	}

	
}
