package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import utilities.WaitHelper;

public class CheckOutPage {
	WebDriver driver;
	WaitHelper wait;
	
	private By billingAddress = By.name("billing_address_id");
	private By firstName = By.id("BillingNewAddress_FirstName");
	private By lastName = By.id("BillingNewAddress_LastName");
	private By billingEmail = By.id("BillingNewAddress_Email");
	private By company = By.id("BillingNewAddress_Company");
	private By billingCountry = By.id("BillingNewAddress_CountryId");
	private By billingState = By.id("BillingNewAddress_StateProvinceId");
	private By city = By.id("BillingNewAddress_City");
	private By address1 = By.id("BillingNewAddress_Address1");
	private By address2 = By.id("BillingNewAddress_Address2");
	private By postalCode = By.id("BillingNewAddress_ZipPostalCode");
	private By phoneNumber = By.id("BillingNewAddress_PhoneNumber");
	private By faxNumber = By.id("BillingNewAddress_FaxNumber");
	private By billingAddressContinue = By.cssSelector(".button-1.new-address-next-step-button");
	
	private By selectShippingAddress = By.id("shipping-address-select");
	private By shippingAddressContinue = By.cssSelector("input[onclick='Shipping.save()']");
	
	private By nextDayAir = By.id("shippingoption_1");
	private By shippinMethodContinue = By.cssSelector("input[onclick='ShippingMethod.save()']");
	
	private By creditCard = By.id("paymentmethod_2");
	private By paymentMethodContinue = By.cssSelector("input[onclick='PaymentMethod.save()']");
	
	private By creditCardDropdown = By.id("CreditCardType");
	private By cardHolderName = By.id("CardholderName");
	private By cardNumber = By.id("CardNumber");
	private By expireMonth = By.id("ExpireMonth");
	private By expireYear = By.id("ExpireYear");
	private By cardCode = By.id("CardCode");
	private By paymentInfoContinue = By.cssSelector("input[onclick='PaymentInfo.save()']");
	
	private By confirmOrderContinue = By.cssSelector("input[onclick='ConfirmOrder.save()']");
	private By orderNumber = By.cssSelector("div[class='master-wrapper-main'] li:nth-child(1)");
	
	
	public CheckOutPage(WebDriver driver, WaitHelper wait ) {
		this.driver = driver;
		this.wait = wait;
	}
	
	public void enterBillingAddress(String billingFirstName, String billingLastName, String billingEmailAddress, String companyName, String countryName, String state, String faxNo, String phoneNo, String postCodeNumber, String billingAddress2, String billingAddress1, String cityName) {
		new Select(driver.findElement(billingAddress)).selectByVisibleText("New Address");
		
		driver.findElement(firstName).clear();
		driver.findElement(firstName).sendKeys(billingFirstName);
		
		driver.findElement(lastName).clear();
		driver.findElement(lastName).sendKeys(billingLastName);
		
		driver.findElement(billingEmail).clear();
		driver.findElement(billingEmail).sendKeys(billingEmailAddress);
		
		driver.findElement(company).clear();
		driver.findElement(company).sendKeys(companyName);
		
		new Select(driver.findElement(billingCountry)).selectByVisibleText(countryName);
		new Select(driver.findElement(billingState)).selectByVisibleText(state);
		
		driver.findElement(city).clear();
		driver.findElement(city).sendKeys(cityName);
		
		driver.findElement(address1).clear();
		driver.findElement(address1).sendKeys(billingAddress1);
		
		driver.findElement(address2).clear();
		driver.findElement(address2).sendKeys(billingAddress2);
		
		driver.findElement(postalCode).clear();
		driver.findElement(postalCode).sendKeys(postCodeNumber);
		
		driver.findElement(phoneNumber).clear();
		driver.findElement(phoneNumber).sendKeys(phoneNo);
		
		driver.findElement(faxNumber).clear();
		driver.findElement(faxNumber).sendKeys(faxNo);
		
		driver.findElement(billingAddressContinue).click();
		
	}
	
	public void enterShippingAddress(String addressName) {
		new Select(driver.findElement(selectShippingAddress)).selectByContainsVisibleText(addressName);
		driver.findElement(shippingAddressContinue).click();
	}
	
	public void selectShippingMethod() {
		driver.findElement(nextDayAir).click();
		driver.findElement(shippinMethodContinue).click();
	}
	
	public void selectPaymentMethod() {
		driver.findElement(creditCard).click();
		driver.findElement(paymentMethodContinue).click();
	}
	
	public void enterPaymentInfo(String cardType, String cardCodeNo, String year, String month, String cardNo, String cardHolder) {
		new Select(driver.findElement(creditCardDropdown)).selectByVisibleText(cardType);
		
		driver.findElement(cardHolderName).clear();
		driver.findElement(cardHolderName).sendKeys(cardHolder);
		
		driver.findElement(cardNumber).clear();
		driver.findElement(cardNumber).sendKeys(cardNo);
		
		new Select(driver.findElement(expireMonth)).selectByVisibleText(month);
		new Select(driver.findElement(expireYear)).selectByVisibleText(year);
		
		driver.findElement(cardCode).clear();
		driver.findElement(cardCode).sendKeys(cardCodeNo);
		
		driver.findElement(paymentInfoContinue).click();
	}
	
	public void confirmOrder() {
		wait.waitForElementToBeClickable(confirmOrderContinue);
		driver.findElement(confirmOrderContinue).click();
	}
	
	public String getOrderNumber() {
		wait.waitForElementToBeVisible(orderNumber);
		String orderText= driver.findElement(orderNumber).getText();
		
		return orderText.replaceAll("[^0-9]","");
	}

}
