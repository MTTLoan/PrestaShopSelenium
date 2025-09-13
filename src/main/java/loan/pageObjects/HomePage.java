package loan.pageObjects;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import loan.abstractComponents.AbstractComponent;

public class HomePage extends AbstractComponent {
	WebDriver driver;

	public HomePage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = ".card")
	List<WebElement> products;
	
	@FindBy(id = "search-query")
	WebElement searchBox;
	
	By productBy = By.cssSelector(".card");
	
	public List<WebElement> getProducts(){
		//waitForElementToAppear(productNameBy); //đã xh element nhưng chưa hiện text
		waitForTextToAppear(productBy);
		return products;
	}
	
	public WebElement getProductByName (String productName){
		WebElement prod = getProducts().stream().filter(product -> 
		product.findElement(By.cssSelector(".card-title")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	
	public ProductDetailPage goToProductDetail (String productName){
		WebElement prod = getProductByName(productName);
		prod.click();
		ProductDetailPage productDetailPage = new ProductDetailPage(driver);
		return productDetailPage;
	}
	
	public List<WebElement> searchProduct (String keyword) {
		waitForWebElementToAppear(searchBox);
		searchBox.clear();
		searchBox.sendKeys(keyword);
		searchBox.sendKeys(Keys.ENTER);
		waitForTextToAppear(productBy);
		return products;
	}
	
	
}
