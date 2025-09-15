package loan.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import loan.abstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
    @FindBy(id = "street")
    WebElement street;

    @FindBy(id = "city")
    WebElement city;
    
    @FindBy(id = "state")
    WebElement state;

    @FindBy(id = "country")
    WebElement country;

    @FindBy(id = "postal_code")
    WebElement postalCode;
    
    @FindBy(css = "[data-test='proceed-3']")
    WebElement placeOrderBtn;
    
    @FindBy(id = "payment-method")
    WebElement paymentMethod;
    
    @FindBy(css = "[data-test='finish']")
    WebElement checkoutBtn;
    
    @FindBy(css = "[data-test='payment-success-message']")
    WebElement alertSuccess;
    
    @FindBy(css = "#order-confirmation span")
    WebElement invoiceId;

    public void fillCheckoutForm(String streetInput, String cityInput, String stateInput, String countryInput, String postalCodeInput) {
    	street.sendKeys(streetInput);
        city.sendKeys(cityInput);
        state.sendKeys(stateInput);
        country.sendKeys(countryInput);
        postalCode.sendKeys(postalCodeInput);
        waitForWebElementToClickable(placeOrderBtn);
        placeOrderBtn.click();
    }

    public void choicePaymentMethod() {
    	waitForWebElementToAppear(paymentMethod);
    	Select dropdown = new Select(paymentMethod);
    	dropdown.selectByValue("cash-on-delivery");
    	checkoutBtn.click();
    }
    
    public String getAlertSuccess() {
    	waitForWebElementToAppear(alertSuccess);
    	return alertSuccess.getText();
    }
    
    public String getInvoiceId() {
    	checkoutBtn.click();
    	waitForWebElementToAppear(invoiceId);
    	return invoiceId.getText();
    }
}
