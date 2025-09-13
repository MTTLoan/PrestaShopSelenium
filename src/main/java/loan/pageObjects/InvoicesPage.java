package loan.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import loan.abstractComponents.AbstractComponent;

public class InvoicesPage extends AbstractComponent {
	WebDriver driver;

	public InvoicesPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "table tbody tr")
    List<WebElement> invoices;

    @FindBy(css = "table tbody tr td:first-child")
    List<WebElement> invoiceIds;

    By invoicesBy = By.cssSelector("table tbody tr");
    public boolean verifyInvoiceDisplay(String invoiceId) {
        waitForElementToAppear(invoicesBy);
        return invoiceIds.stream()
                .anyMatch(e -> e.getText().equalsIgnoreCase(invoiceId));
    }
}
