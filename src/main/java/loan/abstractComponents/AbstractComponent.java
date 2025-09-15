package loan.abstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import loan.pageObjects.CartPage;
import loan.pageObjects.HomePage;
import loan.pageObjects.InvoicesPage;

public class AbstractComponent {
	public WebDriver driver;
	
	public AbstractComponent(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "a[data-test='nav-home']")
	WebElement homeNav;
	
	@FindBy(css = "[routerlink='/checkout']")
	WebElement cartNav;
	
	@FindBy(css = "[data-test='nav-menu']")
	WebElement navMenu;
	
	@FindBy(css = "[data-test='nav-my-invoices']")
	WebElement myInvoicesLink;
	
	public void waitForElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void waitForWebElementToAppear(WebElement findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	
	public void waitForTextToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//Chỉ cần chờ cho element có text khác rỗng.
		wait.until(ExpectedConditions.not(
			    ExpectedConditions.textToBe(By.cssSelector(".card-title"), "")
		));
	}
	
	public void waitForWebElementToDisappear(WebElement ele) throws InterruptedException {
//		Thread.sleep(1000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	
	public void waitForWebElementToClickable(WebElement findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(findBy));
	}
	
	public int getCartCount() {
		if (driver.findElements(By.id("lblCartCount")).isEmpty()) {
	        return 0;
	    } else {
	        return Integer.parseInt(driver.findElement(By.id("lblCartCount")).getText());
	    }
	}
	
	public HomePage goToHomePage () {
		homeNav.click();
		HomePage homePage = new HomePage(driver);
		return homePage;
	}
	
	public CartPage goToCartPage () {
		cartNav.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	
	public InvoicesPage goToInvoicesPage() {
		navMenu.click();
	    waitForWebElementToAppear(myInvoicesLink);
	    myInvoicesLink.click();
	    return new InvoicesPage(driver);
	}
}
