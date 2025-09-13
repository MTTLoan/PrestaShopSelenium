package loan.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import loan.abstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = ".product-title")
	List<WebElement> productTitles;
	
	@FindBy(css = "table .ng-star-inserted")
	List<WebElement> products;
	
	@FindBy(css = ".toast-message")
	WebElement toastMessage;
	
	By productTitlesBy = By.cssSelector(".product-title");
	By productBy = By.cssSelector(".ng-star-inserted");
	
	@FindBy(css = "[data-test='proceed-1']")
	WebElement checkoutBtn1;
	
	@FindBy(css = "[data-test='proceed-2']")
	WebElement checkoutBtn2;
	
	public String getToastMessage() {
		return toastMessage.getText();
	}
	
	public Boolean verifyProductDisplay(String productName) {
		waitForTextToAppear(productTitlesBy);
		Boolean match = productTitles.stream().anyMatch(cartProduct -> cartProduct.getText().contains(productName));
		return match;
	}
	
	public List<WebElement> getProducts(){
		waitForElementToAppear(productBy);
		return products;
	}
	
	public WebElement getProductByName(String productName) {
		WebElement prod = getProducts().stream().filter(product -> 
			product.findElement(By.cssSelector(".product-title")).getText().equals(productName+" ")).findFirst().orElse(null);
		return prod;
	}
	
	public void updateQuantity(String productName, int quantity) {
		WebElement cartQuantityInput = getProductByName(productName).findElement(By.cssSelector("input[data-test='product-quantity']"));
        cartQuantityInput.clear();
        cartQuantityInput.sendKeys(String.valueOf(quantity));
        cartQuantityInput.sendKeys(Keys.ENTER);  
        waitForWebElementToAppear(toastMessage); 
    }
	
	public void removeProduct(String productName) {
		getProductByName(productName).findElement(By.className("btn-danger")).click();
		waitForWebElementToAppear(toastMessage); 
    }
	
	public CheckoutPage goToCheckoutPage() {
	    checkoutBtn1.click();
	    waitForWebElementToAppear(checkoutBtn2);
	    checkoutBtn2.click();
	    return new CheckoutPage(driver);
	}
}
