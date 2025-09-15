package loan.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import loan.abstractComponents.AbstractComponent;

public class ProductDetailPage extends AbstractComponent {
	WebDriver driver;

	public ProductDetailPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "h1[data-test='product-name']")
	WebElement productName;
	
	@FindBy(id = "btn-add-to-cart")
	WebElement btnAddToCart;
	
	@FindBy(id = "btn-increase-quantity")
    WebElement btnIncreaseQuantity;

    @FindBy(id = "quantity-input")
    WebElement quantityInput;
	
	@FindBy(css = ".toast-success")
	WebElement toastMessage;
	
	public String getProductName() {
		return productName.getText();
	}
	
	public void addProductToCart(int quantity) {
        for (int i = 1; i < quantity; i++) {
            btnIncreaseQuantity.click();
        }

        btnAddToCart.click();
        waitForWebElementToAppear(toastMessage);
        toastMessage.click();
    }
}
